package com.ostafon.library.service.interfaces;

import com.ostafon.library.model.dto.review.CreateReviewDto;
import org.springframework.http.ResponseEntity;

public interface IReviewService {

    ResponseEntity<?> addReview(CreateReviewDto dto);

    ResponseEntity<?> getReviewsByBook(Long bookId);

    ResponseEntity<?> blockReview(Long reviewId);
}
