package com.demo.Hotelbookingemanagement.dto;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

public class AuthRequestTest {

    @Test
    public void testConstructorAndGetters() {
        AuthRequest request = new AuthRequest("user@example.com", "securePassword");
        assertThat(request.getEmail()).isEqualTo("user@example.com");
        assertThat(request.getPassword()).isEqualTo("securePassword");
    }

    @Test
    public void testSetters() {
        AuthRequest request = new AuthRequest();
        request.setEmail("admin@example.com");
        request.setPassword("adminPass");

        assertThat(request.getEmail()).isEqualTo("admin@example.com");
        assertThat(request.getPassword()).isEqualTo("adminPass");
    }

    @Test
    public void testDefaultConstructor() {
        AuthRequest emptyRequest = new AuthRequest();
        assertThat(emptyRequest).isNotNull();
        assertThat(emptyRequest.getEmail()).isNull();
        assertThat(emptyRequest.getPassword()).isNull();
    }
}