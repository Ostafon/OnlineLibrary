package com.ostafon.library.model.dto.review;

public class CreateReviewDto {
    private Long bookId;
    private Integer rating;
    private String text;

    public Long getBookId() {
        return this.bookId;
    }

    public Integer getRating() {
        return this.rating;
    }

    public String getText() {
        return this.text;
    }

    public void setBookId(Long bookId) {
        this.bookId = bookId;
    }

    public void setRating(Integer rating) {
        this.rating = rating;
    }

    public void setText(String text) {
        this.text = text;
    }
}
