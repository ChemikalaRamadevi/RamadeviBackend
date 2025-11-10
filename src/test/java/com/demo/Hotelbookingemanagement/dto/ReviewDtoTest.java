package com.demo.Hotelbookingemanagement.dto;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDateTime;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ReviewDtoTest {

    private ReviewDto reviewDto;

    @BeforeEach
    public void setUp() {
        reviewDto = new ReviewDto(1L, 5, "Excellent service!", LocalDateTime.of(2023, 11, 5, 10, 30));
    }

    @Test
    public void testConstructorAndGetters() {
        assertThat(reviewDto.getId()).isEqualTo(1L);
        assertThat(reviewDto.getRating()).isEqualTo(5);
        assertThat(reviewDto.getComment()).isEqualTo("Excellent service!");
        assertThat(reviewDto.getCreatedAt()).isEqualTo(LocalDateTime.of(2023, 11, 5, 10, 30));
    }

    @Test
    public void testSetters() {
        reviewDto.setId(2L);
        reviewDto.setRating(4);
        reviewDto.setComment("Very good experience");
        reviewDto.setCreatedAt(LocalDateTime.of(2023, 11, 6, 12, 0));

        assertThat(reviewDto.getId()).isEqualTo(2L);
        assertThat(reviewDto.getRating()).isEqualTo(4);
        assertThat(reviewDto.getComment()).isEqualTo("Very good experience");
        assertThat(reviewDto.getCreatedAt()).isEqualTo(LocalDateTime.of(2023, 11, 6, 12, 0));
    }

    @Test
    public void testDefaultConstructor() {
        ReviewDto emptyDto = new ReviewDto(null, 0, null, null);
        assertThat(emptyDto).isNotNull();
    }
}