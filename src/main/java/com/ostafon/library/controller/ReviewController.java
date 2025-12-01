package com.ostafon.library.controller;

import com.ostafon.library.model.dto.review.CreateReviewDto;
import com.ostafon.library.service.interfaces.IReviewService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/reviews")
public class ReviewController {

    private final IReviewService service;

    public ReviewController(IReviewService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<?> addReview(@RequestBody CreateReviewDto dto) {
        return service.addReview(dto);
    }

    @GetMapping("/book/{id}")
    public ResponseEntity<?> getByBook(@PathVariable Long id) {
        return service.getReviewsByBook(id);
    }

    @PutMapping("/{id}/block")
    public ResponseEntity<?> block(@PathVariable Long id) {
        return service.blockReview(id);
    }
}
