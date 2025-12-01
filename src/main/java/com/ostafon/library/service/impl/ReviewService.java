package com.ostafon.library.service.impl;

import com.ostafon.library.model.dto.review.CreateReviewDto;
import com.ostafon.library.model.dto.review.ReviewDto;
import com.ostafon.library.model.entities.Review;
import com.ostafon.library.model.entities.User;
import com.ostafon.library.repo.BookRepository;
import com.ostafon.library.repo.ReviewRepository;
import com.ostafon.library.repo.UserRepository;
import com.ostafon.library.security.CustomUserDetails;
import com.ostafon.library.service.interfaces.IReviewService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service

public class ReviewService implements IReviewService {


    private final ReviewRepository repo;
    private final BookRepository bookRepo;
    private final UserRepository userRepo;

    public ReviewService(ReviewRepository repo, BookRepository bookRepo, UserRepository userRepo) {
        this.repo = repo;
        this.bookRepo = bookRepo;
        this.userRepo = userRepo;
    }

    private User getAuth() {
        CustomUserDetails cud =
                (CustomUserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        return userRepo.findById(cud.getId()).orElseThrow();
    }

    @Override
    public ResponseEntity<?> addReview(CreateReviewDto dto) {

        var bookOpt = bookRepo.findById(dto.getBookId());
        if (bookOpt.isEmpty()) return ResponseEntity.status(404).body("Book not found");

        if (dto.getRating() < 1 || dto.getRating() > 5)
            return ResponseEntity.badRequest().body("Rating must be 1-5");

        Review r = new Review();
        r.setBook(bookOpt.get());
        r.setUser(getAuth());
        r.setRating(dto.getRating());
        r.setText(dto.getText());

        repo.save(r);

        return ResponseEntity.ok("Review added");
    }

    @Override
    public ResponseEntity<?> getReviewsByBook(Long bookId) {
        var bookOpt = bookRepo.findById(bookId);
        if (bookOpt.isEmpty()) return ResponseEntity.status(404).body("Book not found");

        return ResponseEntity.ok(
                repo.findByBook(bookOpt.get())
                        .stream().map(this::toDto).toList()
        );
    }


    @PreAuthorize("hasRole('ADMIN')")
    @Override
    public ResponseEntity<?> blockReview(Long reviewId) {
        var opt = repo.findById(reviewId);
        if (opt.isEmpty()) return ResponseEntity.status(404).body("Review not found");

        var r = opt.get();
        r.setBlocked(true);
        repo.save(r);

        return ResponseEntity.ok("Review blocked");
    }

    private ReviewDto toDto(Review r) {
        ReviewDto dto = new ReviewDto();
        dto.setId(r.getId());
        dto.setUserId(r.getUser().getId());
        dto.setUsername(r.getUser().getUsername());
        dto.setBookId(r.getBook().getId());
        dto.setBookTitle(r.getBook().getTitle());
        dto.setRating(r.getRating());
        dto.setText(r.getText());
        dto.setBlocked(r.isBlocked());
        return dto;
    }
}
