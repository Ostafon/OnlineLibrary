package com.ostafon.library.service.impl;

import com.ostafon.library.model.entities.Book;
import com.ostafon.library.model.dto.book.BookDto;
import com.ostafon.library.model.dto.book.CreateBookDto;
import com.ostafon.library.model.dto.book.UpdateBookDto;
import com.ostafon.library.repo.BookRepository;
import com.ostafon.library.service.interfaces.IBookService;
import com.ostafon.library.utils.BookSpecification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookService implements IBookService {

    private final BookRepository repo;

    public BookService(BookRepository repo) {
        this.repo = repo;
    }

    @Override
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    public ResponseEntity<?> getAllBooks() {
        List<Book> books = repo.findAll();
        return ResponseEntity.ok(books);
    }

    @Override
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    public ResponseEntity<?> getBookById(Long id) {
       Book book = repo.findById(id).orElse(null);
       if (book == null) {
           return ResponseEntity.status(404).body("Book not found");
       }
       return ResponseEntity.ok(book);
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> createBook(CreateBookDto dto) {

        Book book = new Book();
        book.setTitle(dto.getTitle());
        book.setAuthor(dto.getAuthor());
        book.setCategory(dto.getCategory());
        book.setYear(dto.getYear());
        book.setQuantity(dto.getQuantity());
        book.setDescription(dto.getDescription());

        repo.save(book);

        return ResponseEntity.ok(book);
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> updateBook(Long id, UpdateBookDto dto) {
        Book book = repo.findById(id).orElse(null);

        if (book == null) {
            return ResponseEntity.status(404).body("Book not found");
        }

        if (dto.getTitle() != null) book.setTitle(dto.getTitle());
        if (dto.getAuthor() != null) book.setAuthor(dto.getAuthor());
        if (dto.getCategory() != null) book.setCategory(dto.getCategory());
        if (dto.getYear() != null) book.setYear(dto.getYear());
        if (dto.getQuantity() != null) book.setQuantity(dto.getQuantity());
        if (dto.getDescription() != null) book.setDescription(dto.getDescription());

        repo.save(book);

        return ResponseEntity.ok(book);
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> deleteBook(Long id) {

        if (!repo.existsById(id))
            return ResponseEntity.status(404).body("Book not found");

        repo.deleteById(id);

        return ResponseEntity.ok("Book deleted");
    }

    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> createBulk(List<BookDto> books) {
        List<Book> bookList = new ArrayList<>();
        for (BookDto dto : books) {
            Book book = new Book();
            book.setTitle(dto.getTitle());
            book.setAuthor(dto.getAuthor());
            book.setCategory(dto.getCategory());
            book.setYear(dto.getYear());
            book.setQuantity(dto.getQuantity());
            book.setDescription(dto.getDescription());
            bookList.add(book);
        }
        repo.saveAll(bookList);

        return ResponseEntity.ok("Bulk insert OK: " + books.size());
    }


    @Override
    public ResponseEntity<?> search(
            String title,
            String author,
            String category,
            Integer year,
            String sortBy,
            Integer page,
            Integer size
    ) {

        Specification<Book> spec = Specification
                .where(BookSpecification.hasTitle(title))
                .and(BookSpecification.hasAuthor(author))
                .and(BookSpecification.hasCategory(category))
                .and(BookSpecification.hasYear(year));


        Sort sort = Sort.unsorted();

        if ("year_asc".equalsIgnoreCase(sortBy))
            sort = Sort.by(Sort.Direction.ASC, "year");
        else if ("year_desc".equalsIgnoreCase(sortBy))
            sort = Sort.by(Sort.Direction.DESC, "year");
        else if ("category_asc".equalsIgnoreCase(sortBy))
            sort = Sort.by(Sort.Direction.ASC, "category");
        else if ("category_desc".equalsIgnoreCase(sortBy))
            sort = Sort.by(Sort.Direction.DESC, "category");


        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Book> result = repo.findAll(spec, pageable);

        return ResponseEntity.ok(result);
    }



}
