package com.ostafon.library.model.entities;

import com.ostafon.library.model.enums.BorrowStatus;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "borrows")
public class Borrow {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // кто взял
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    // какую книгу взял
    @ManyToOne
    @JoinColumn(name = "book_id")
    private Book book;

    private LocalDateTime borrowedAt;
    private LocalDateTime returnAt;

    @Enumerated(EnumType.STRING)
    private BorrowStatus status;

    public Long getId() {
        return this.id;
    }

    public User getUser() {
        return this.user;
    }

    public Book getBook() {
        return this.book;
    }

    public LocalDateTime getBorrowedAt() {
        return this.borrowedAt;
    }

    public LocalDateTime getReturnAt() {
        return this.returnAt;
    }

    public BorrowStatus getStatus() {
        return this.status;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public void setBorrowedAt(LocalDateTime borrowedAt) {
        this.borrowedAt = borrowedAt;
    }

    public void setReturnAt(LocalDateTime returnAt) {
        this.returnAt = returnAt;
    }

    public void setStatus(BorrowStatus status) {
        this.status = status;
    }
}
