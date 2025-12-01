package com.ostafon.library.service.impl;

import com.ostafon.library.model.dto.borrow.BorrowDto;
import com.ostafon.library.model.entities.Borrow;
import com.ostafon.library.model.entities.User;
import com.ostafon.library.model.enums.BorrowStatus;
import com.ostafon.library.repo.BookRepository;
import com.ostafon.library.repo.BorrowRepository;
import com.ostafon.library.repo.UserRepository;
import com.ostafon.library.security.CustomUserDetails;
import com.ostafon.library.service.interfaces.IBorrowService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BorrowService implements IBorrowService {

    private final BorrowRepository borrowRepo;
    private final BookRepository bookRepo;
    private final UserRepository userRepo;

    @Value(value = "${borrow.max}")
    private  int MAX_ACTIVE_BORROWS;

    @Value(value = "${borrow.days}")
    private  int DEFAULT_BORROW_DAYS;

    public BorrowService(BorrowRepository borrowRepo, BookRepository bookRepo, UserRepository userRepo) {
        this.borrowRepo = borrowRepo;
        this.bookRepo = bookRepo;
        this.userRepo = userRepo;
    }

    private User getAuth() {
        CustomUserDetails cud = (CustomUserDetails)
                SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        return userRepo.findById(cud.getId())
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    private void checkOverdue(Borrow b) {
        if (b.getStatus() == BorrowStatus.BORROWED &&
                b.getReturnAt().isBefore(LocalDateTime.now())) {
            b.setStatus(BorrowStatus.OVERDUE);
            borrowRepo.save(b);
        }
    }


    @Override
    public ResponseEntity<?> borrowBook(Long bookId) {

        var user = getAuth();

        // Ограничение: макс 5 одновременно
        long active = borrowRepo.countByUserAndStatus(user, BorrowStatus.BORROWED);
        if (active >= MAX_ACTIVE_BORROWS) {
            return ResponseEntity.badRequest()
                    .body("You have reached the maximum number of borrowed books (" + MAX_ACTIVE_BORROWS + ")");
        }

        var bookOpt = bookRepo.findById(bookId);
        if (bookOpt.isEmpty()) return ResponseEntity.status(404).body("Book not found");

        var book = bookOpt.get();

        if (book.getQuantity() <= 0)
            return ResponseEntity.badRequest().body("Book is not available");

        // Уменьшаем количество
        book.setQuantity(book.getQuantity() - 1);
        bookRepo.save(book);

        // Создаём Borrow
        Borrow borrow = new Borrow();
        borrow.setUser(user);
        borrow.setBook(book);
        borrow.setBorrowedAt(LocalDateTime.now());
        borrow.setReturnAt(LocalDateTime.now().plusDays(DEFAULT_BORROW_DAYS));
        borrow.setStatus(BorrowStatus.BORROWED);

        borrowRepo.save(borrow);

        return ResponseEntity.ok("Book borrowed successfully for " +
                DEFAULT_BORROW_DAYS + " days");
    }


    @Override
    public ResponseEntity<?> returnBook(Long borrowId) {

        var borrowOpt = borrowRepo.findById(borrowId);
        if (borrowOpt.isEmpty()) return ResponseEntity.status(404).body("Borrow not found");

        var borrow = borrowOpt.get();

        if (borrow.getStatus() == BorrowStatus.RETURNED) {
            return ResponseEntity.badRequest().body("Book already returned");
        }

        // Обновляем статус
        borrow.setStatus(BorrowStatus.RETURNED);
        borrow.setReturnAt(LocalDateTime.now());
        borrowRepo.save(borrow);

        // Вернуть quantity
        var book = borrow.getBook();
        book.setQuantity(book.getQuantity() + 1);
        bookRepo.save(book);

        return ResponseEntity.ok("Book returned successfully");
    }

    @Override
    public ResponseEntity<?> extendBorrow(Long borrowId, int days) {

        var borrowOpt = borrowRepo.findById(borrowId);
        if (borrowOpt.isEmpty()) return ResponseEntity.status(404).body("Borrow not found");

        var borrow = borrowOpt.get();

        if (borrow.getStatus() != BorrowStatus.BORROWED)
            return ResponseEntity.badRequest().body("Cannot extend this borrow");

        // Проверка на просрочку
        checkOverdue(borrow);

        if (borrow.getStatus() == BorrowStatus.OVERDUE)
            return ResponseEntity.badRequest().body("Borrow is overdue, cannot extend");

        // Продлить
        borrow.setReturnAt(borrow.getReturnAt().plusDays(days));
        borrowRepo.save(borrow);

        return ResponseEntity.ok("Borrow extended by " + days + " days");
    }


    @Override
    public ResponseEntity<?> myBorrows() {

        var user = getAuth();

        List<Borrow> list = borrowRepo.findByUser(user);

        // обновляем просроченные
        list.forEach(this::checkOverdue);

        return ResponseEntity.ok(list.stream().map(this::toDto).toList());
    }


    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> allBorrows() {

        List<Borrow> list = borrowRepo.findAll();

        list.forEach(this::checkOverdue);

        return ResponseEntity.ok(list.stream().map(this::toDto).toList());
    }

    @PreAuthorize("hasRole('ADMIN')")
    @Override
    public ResponseEntity<?> userBorrows(Long userId) {

        var userOpt = userRepo.findById(userId);
        if (userOpt.isEmpty())
            return ResponseEntity.status(404).body("User not found");

        var borrows = borrowRepo.findByUser(userOpt.get());

        borrows.forEach(this::checkOverdue);

        return ResponseEntity.ok(
                borrows.stream().map(this::toDto).toList()
        );
    }

    @PreAuthorize("hasRole('ADMIN')")
    @Override
    public ResponseEntity<?> changeStatus(Long borrowId, String status) {

        var borrowOpt = borrowRepo.findById(borrowId);
        if (borrowOpt.isEmpty())
            return ResponseEntity.status(404).body("Borrow not found");

        var borrow = borrowOpt.get();

        try {
            BorrowStatus newStatus = BorrowStatus.valueOf(status.toUpperCase());
            borrow.setStatus(newStatus);
            borrowRepo.save(borrow);
            return ResponseEntity.ok("Status updated");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Invalid status");
        }
    }




    private BorrowDto toDto(Borrow b) {
        BorrowDto dto = new BorrowDto();
        dto.setId(b.getId());
        dto.setBookId(b.getBook().getId());
        dto.setBookTitle(b.getBook().getTitle());
        dto.setUserId(b.getUser().getId());
        dto.setUserName(b.getUser().getUsername());
        dto.setStatus(b.getStatus().name());
        dto.setBorrowedAt(b.getBorrowedAt().toString());
        dto.setReturnAt(b.getReturnAt() == null ? null : b.getReturnAt().toString());
        return dto;
    }
}
