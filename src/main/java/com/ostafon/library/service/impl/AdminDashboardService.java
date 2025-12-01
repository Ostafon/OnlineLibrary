package com.ostafon.library.service.impl;

import com.ostafon.library.model.dto.admin.AdminStatsDto;
import com.ostafon.library.model.dto.book.TopAuthorDto;
import com.ostafon.library.model.dto.book.TopBookDto;
import com.ostafon.library.repo.BookRepository;
import com.ostafon.library.repo.BorrowRepository;
import com.ostafon.library.repo.UserRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminDashboardService {

    private final UserRepository userRepo;
    private final BookRepository bookRepo;
    private final BorrowRepository borrowRepo;

    public AdminDashboardService(UserRepository userRepo, BookRepository bookRepo, BorrowRepository borrowRepo) {
        this.userRepo = userRepo;
        this.bookRepo = bookRepo;
        this.borrowRepo = borrowRepo;
    }

    @PreAuthorize("hasRole('ADMIN')")
    public AdminStatsDto getStats() {

        AdminStatsDto dto = new AdminStatsDto();

        dto.setUsersCount(userRepo.count());
        dto.setBooksCount(bookRepo.count());
        dto.setBorrowsCount(borrowRepo.count());

        dto.setTopBooks(getTopBooks());
        dto.setTopAuthors(getTopAuthors());

        return dto;
    }

    private List<TopBookDto> getTopBooks() {
        return borrowRepo.getTopBooks().stream()
                .map(obj -> {
                    TopBookDto dto = new TopBookDto();
                    dto.setBookId(Long.valueOf(obj[0].toString()));
                    dto.setTitle((String) obj[1]);
                    dto.setBorrowCount(Long.parseLong(obj[2].toString()));
                    return dto;
                }).toList();
    }

    private List<TopAuthorDto> getTopAuthors() {
        return borrowRepo.getTopAuthors().stream()
                .map(obj -> {
                    TopAuthorDto dto = new TopAuthorDto();
                    dto.setAuthor((String) obj[0]);
                    dto.setBorrowCount(Long.parseLong(obj[1].toString()));
                    return dto;
                }).toList();
    }
}
