package com.demo.Hotelbookingemanagement.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.Hotelbookingemanagement.dto.ReviewDto;
import com.demo.Hotelbookingemanagement.entities.Review;
import com.demo.Hotelbookingemanagement.service.ReviewService;

@RestController
@RequestMapping("/api/reviews")
//@CrossOrigin(origins = "*")
public class ReviewController {

    private static final Logger logger = LogManager.getLogger(ReviewController.class);

    @Autowired
    private ReviewService reviewService;

    // ✅ Add a new review
    @PostMapping
    public ResponseEntity<Review> addReview(@RequestBody Review review) {
        logger.info("Adding review for hotel ID: {}, user ID: {}", 
            review.getHotel() != null ? review.getHotel().getId() : null,
            review.getUser() != null ? review.getUser().getId() : null);

        Review savedReview = reviewService.addReview(review);
        return ResponseEntity.ok(savedReview);
    }

    // ✅ Get reviews by hotel ID (DTO response)
    @GetMapping("/hotel/{hotelId}")
    public ResponseEntity<List<ReviewDto>> getReviewsByHotel(@PathVariable Long hotelId) {
        logger.info("Fetching reviews for hotel ID: {}", hotelId);

        List<Review> reviews = reviewService.getReviewsByHotel(hotelId);

        List<ReviewDto> response = reviews.stream()
            .map(r -> new ReviewDto(
                r.getId(),
                r.getRating(),
                r.getComment(),
                r.getCreatedAt()
            ))
            .collect(Collectors.toList());

        return ResponseEntity.ok(response);
    }
}