package com.demo.Hotelbookingemanagement.entities;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDateTime;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ReviewTest {

    private Review review;
    private Hotel hotel;
    private User user;

    @BeforeEach
    public void setUp() {
        hotel = new Hotel(); // Assuming default constructor exists
        user = new User();   // Assuming default constructor exists

        review = new Review(1L, 4, "Great stay!", LocalDateTime.of(2023, 10, 15, 10, 30), hotel, user);
    }

    @Test
    public void testConstructorAndGetters() {
        assertThat(review.getId()).isEqualTo(1L);
        assertThat(review.getRating()).isEqualTo(4);
        assertThat(review.getComment()).isEqualTo("Great stay!");
        assertThat(review.getCreatedAt()).isEqualTo(LocalDateTime.of(2023, 10, 15, 10, 30));
        assertThat(review.getHotel()).isEqualTo(hotel);
        assertThat(review.getUser()).isEqualTo(user);
    }

    @Test
    public void testSetters() {
        Hotel newHotel = new Hotel();
        User newUser = new User();

        review.setRating(5);
        review.setComment("Excellent service!");
        review.setCreatedAt(LocalDateTime.of(2023, 11, 1, 12, 0));
        review.setHotel(newHotel);
        review.setUser(newUser);

        assertThat(review.getRating()).isEqualTo(5);
        assertThat(review.getComment()).isEqualTo("Excellent service!");
        assertThat(review.getCreatedAt()).isEqualTo(LocalDateTime.of(2023, 11, 1, 12, 0));
        assertThat(review.getHotel()).isEqualTo(newHotel);
        assertThat(review.getUser()).isEqualTo(newUser);
    }

    @Test
    public void testDefaultCreatedAtInNoArgConstructor() {
        Review newReview = new Review();
        assertThat(newReview.getCreatedAt()).isNotNull();
        assertThat(newReview.getCreatedAt()).isBeforeOrEqualTo(LocalDateTime.now());
    }
}
