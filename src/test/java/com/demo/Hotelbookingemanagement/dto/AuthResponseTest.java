package com.demo.Hotelbookingemanagement.dto;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

public class AuthResponseTest {

    @Test
    public void testConstructorAndGetter() {
        AuthResponse response = new AuthResponse("sample-token-123");
        assertThat(response.getToken()).isEqualTo("sample-token-123");
    }

    @Test
    public void testSetter() {
        AuthResponse response = new AuthResponse();
        response.setToken("new-token-456");
        assertThat(response.getToken()).isEqualTo("new-token-456");
    }

    @Test
    public void testDefaultConstructor() {
        AuthResponse response = new AuthResponse();
        assertThat(response).isNotNull();
        assertThat(response.getToken()).isNull();
    }
}