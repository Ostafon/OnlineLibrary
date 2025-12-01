package com.ostafon.library.model.dto.borrow;

public class CreateBorrowDto {
    private Long bookId;

    public Long getBookId() {
        return this.bookId;
    }

    public void setBookId(Long bookId) {
        this.bookId = bookId;
    }
}
