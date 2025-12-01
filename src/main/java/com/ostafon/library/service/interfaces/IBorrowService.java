package com.ostafon.library.service.interfaces;

import org.springframework.http.ResponseEntity;

public interface IBorrowService {


    ResponseEntity<?> borrowBook(Long bookId);

    ResponseEntity<?> returnBook(Long borrowId);

    ResponseEntity<?> extendBorrow(Long borrowId, int days);

    ResponseEntity<?> myBorrows();

    ResponseEntity<?> allBorrows();

    ResponseEntity<?> userBorrows(Long userId);

    ResponseEntity<?> changeStatus(Long borrowId, String status);
}
