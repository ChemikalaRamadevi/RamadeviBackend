package com.demo.Hotelbookingemanagement.controllers;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import com.demo.Hotelbookingemanagement.controller.ReviewController;
import com.demo.Hotelbookingemanagement.dto.ReviewDto;
import com.demo.Hotelbookingemanagement.entities.Hotel;
import com.demo.Hotelbookingemanagement.entities.Review;
import com.demo.Hotelbookingemanagement.entities.User;
import com.demo.Hotelbookingemanagement.service.ReviewService;
public class ReviewControllerTest {
    @Mock
    private ReviewService reviewService;
    @InjectMocks
    private ReviewController reviewController;
    private Review review;
    private Hotel hotel;
    private User user;
    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        hotel = new Hotel();
        hotel.setId(1L);
        user = new User();
        user.setId(2L);
        review = new Review();
        review.setId(100L);
        review.setRating(4);
        review.setComment("Great stay!");
        review.setCreatedAt(LocalDateTime.now());
        review.setHotel(hotel);
        review.setUser(user);
    }
    @Test
    void testAddReview() {
        when(reviewService.addReview(any(Review.class))).thenReturn(review);
        ResponseEntity<Review> response = reviewController.addReview(review);
        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
        assertEquals(review, response.getBody());
        verify(reviewService, times(1)).addReview(review);
    }
    @Test
    void testGetReviewsByHotel() {
        when(reviewService.getReviewsByHotel(1L)).thenReturn(Arrays.asList(review));
        ResponseEntity<List<ReviewDto>> response = reviewController.getReviewsByHotel(1L);
        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
        assertEquals(1, response.getBody().size());
        ReviewDto dto = response.getBody().get(0);
        assertEquals(review.getId(), dto.getId());
        assertEquals(review.getRating(), dto.getRating());
        assertEquals(review.getComment(), dto.getComment());
        assertEquals(review.getCreatedAt(), dto.getCreatedAt());
        verify(reviewService, times(1)).getReviewsByHotel(1L);
    }
}
 