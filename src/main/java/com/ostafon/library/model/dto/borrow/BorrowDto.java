package com.ostafon.library.model.dto.borrow;

public class BorrowDto {
    private Long id;
    private Long userId;
    private Long bookId;
    private String bookTitle;
    private String userName;
    private String status;
    private String borrowedAt;
    private String returnAt;

    public Long getId() {
        return this.id;
    }

    public Long getUserId() {
        return this.userId;
    }

    public Long getBookId() {
        return this.bookId;
    }

    public String getBookTitle() {
        return this.bookTitle;
    }

    public String getUserName() {
        return this.userName;
    }

    public String getStatus() {
        return this.status;
    }

    public String getBorrowedAt() {
        return this.borrowedAt;
    }

    public String getReturnAt() {
        return this.returnAt;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public void setBookId(Long bookId) {
        this.bookId = bookId;
    }

    public void setBookTitle(String bookTitle) {
        this.bookTitle = bookTitle;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setBorrowedAt(String borrowedAt) {
        this.borrowedAt = borrowedAt;
    }

    public void setReturnAt(String returnAt) {
        this.returnAt = returnAt;
    }
}
