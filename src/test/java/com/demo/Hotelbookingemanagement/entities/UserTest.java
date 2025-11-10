package com.demo.Hotelbookingemanagement.entities;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.demo.Hotelbookingemanagement.enums.Role;

public class UserTest {

    private User user;

    @BeforeEach
    public void setUp() {
        user = new User(1L, "John Doe", "john@example.com", "securePass123", Role.CUSTOMER, 9876543210L);
    }

    @Test
    public void testUserConstructorAndGetters() {
        assertThat(user.getId()).isEqualTo(1L);
        assertThat(user.getName()).isEqualTo("John Doe");
        assertThat(user.getEmail()).isEqualTo("john@example.com");
        assertThat(user.getPassword()).isEqualTo("securePass123");
        assertThat(user.getRole()).isEqualTo(Role.CUSTOMER);
        assertThat(user.getPhone()).isEqualTo(9876543210L);
    }

    @Test
    public void testSetters() {
        user.setName("Jane Doe");
        user.setEmail("jane@example.com");
        user.setPassword("newPass456");
        user.setRole(Role.ADMIN);
        user.setPhone(1234567890L);

        assertThat(user.getName()).isEqualTo("Jane Doe");
        assertThat(user.getEmail()).isEqualTo("jane@example.com");
        assertThat(user.getPassword()).isEqualTo("newPass456");
        assertThat(user.getRole()).isEqualTo(Role.ADMIN);
        assertThat(user.getPhone()).isEqualTo(1234567890L);
    }

    @Test
    public void testBookingsAndReviewsInitialization() {
        user.setBookings(new ArrayList<>());
        user.setReviews(new ArrayList<>());

        assertThat(user.getBookings()).isNotNull();
        assertThat(user.getReviews()).isNotNull();
        assertThat(user.getBookings()).isEmpty();
        assertThat(user.getReviews()).isEmpty();
    }
}