package com.ostafon.library.controller;

import com.ostafon.library.service.impl.BorrowService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/borrow")
public class BorrowController {

    private final BorrowService service;

    public BorrowController(BorrowService service) {
        this.service = service;
    }

    @PostMapping("/{bookId}")
    public ResponseEntity<?> borrow(@PathVariable Long bookId) {
        return service.borrowBook(bookId);
    }

    @PostMapping("/return/{borrowId}")
    public ResponseEntity<?> returnBook(@PathVariable Long borrowId) {
        return service.returnBook(borrowId);
    }

    @PostMapping("/extend/{borrowId}")
    public ResponseEntity<?> extend(
            @PathVariable Long borrowId,
            @RequestParam int days
    ) {
        return service.extendBorrow(borrowId, days);
    }

    @GetMapping("/me")
    public ResponseEntity<?> myBorrows() {
        return service.myBorrows();
    }

    @GetMapping("/all")
    public ResponseEntity<?> all() {
        return service.allBorrows();
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/user/{id}")
    public ResponseEntity<?> userBorrows(@PathVariable Long id) {
        return service.userBorrows(id);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{borrowId}/status")
    public ResponseEntity<?> changeStatus(
            @PathVariable Long borrowId,
            @RequestParam String status
    ) {
        return service.changeStatus(borrowId, status);
    }

}
