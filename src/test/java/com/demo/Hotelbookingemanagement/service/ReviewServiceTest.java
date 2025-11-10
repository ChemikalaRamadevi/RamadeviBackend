package com.demo.Hotelbookingemanagement.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import com.demo.Hotelbookingemanagement.entities.Hotel;
import com.demo.Hotelbookingemanagement.entities.Review;
import com.demo.Hotelbookingemanagement.entities.User;
import com.demo.Hotelbookingemanagement.repository.HotelRepository;
import com.demo.Hotelbookingemanagement.repository.ReviewRepository;
import com.demo.Hotelbookingemanagement.repository.UserRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

public class ReviewServiceTest {

    @Mock
    private HotelRepository hotelRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private ReviewRepository reviewRepository;

    @InjectMocks
    private ReviewService reviewService;

    private Review review;
    private Hotel hotel;
    private User user;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);

        hotel = new Hotel();
        hotel.setId(1L);

        user = new User();
        user.setId(1L);

        review = new Review();
        review.setId(1L);
        review.setRating(5);
        review.setComment("Excellent stay!");
        review.setHotel(hotel);
        review.setUser(user);
    }

    @Test
    public void testAddReview_Success() {
        when(hotelRepository.findById(1L)).thenReturn(Optional.of(hotel));
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(reviewRepository.save(any(Review.class))).thenReturn(review);

        Review savedReview = reviewService.addReview(review);

        assertThat(savedReview).isNotNull();
        assertThat(savedReview.getRating()).isEqualTo(5);
        assertThat(savedReview.getComment()).isEqualTo("Excellent stay!");
        verify(hotelRepository).findById(1L);
        verify(userRepository).findById(1L);
        verify(reviewRepository).save(review);
    }

    @Test
    public void testAddReview_HotelNotFound() {
        when(hotelRepository.findById(1L)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            reviewService.addReview(review);
        });

        assertThat(exception.getMessage()).isEqualTo("Hotel not found with id: 1");
    }

    @Test
    public void testAddReview_UserNotFound() {
        when(hotelRepository.findById(1L)).thenReturn(Optional.of(hotel));
        when(userRepository.findById(1L)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            reviewService.addReview(review);
        });

        assertThat(exception.getMessage()).isEqualTo("User not found with id: 1");
    }

    @Test
    public void testGetReviewsByHotel() {
        when(reviewRepository.findByHotelId(1L)).thenReturn(Arrays.asList(review));

        List<Review> reviews = reviewService.getReviewsByHotel(1L);

        assertThat(reviews).isNotEmpty();
        assertThat(reviews.get(0).getRating()).isEqualTo(5);
        verify(reviewRepository).findByHotelId(1L);
    }
}