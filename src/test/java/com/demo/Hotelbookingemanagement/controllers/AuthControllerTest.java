package com.demo.Hotelbookingemanagement.controllers;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import com.demo.Hotelbookingemanagement.controller.AuthController;
import com.demo.Hotelbookingemanagement.dto.AuthRequest;
import com.demo.Hotelbookingemanagement.dto.AuthResponse;
import com.demo.Hotelbookingemanagement.entities.User;
import com.demo.Hotelbookingemanagement.service.AuthService;
public class AuthControllerTest {
    @Mock
    private AuthService authService;
    @InjectMocks
    private AuthController authController;
    private User user;
    private AuthRequest authRequest;
    private AuthResponse authResponse;
    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        user = new User();
        user.setEmail("test@example.com");
        user.setPassword("securePassword");
        authRequest = new AuthRequest();
        authRequest.setEmail("test@example.com");
        authRequest.setPassword("securePassword");
        authResponse = new AuthResponse();
        authResponse.setToken("mock-jwt-token");
       
    }
    @Test
    void testRegisterUser() {
        when(authService.register(any(User.class))).thenReturn("User registered successfully");
        ResponseEntity<String> response = authController.registerUser(user);
        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
        assertEquals("User registered successfully", response.getBody());
        verify(authService, times(1)).register(user);
    }
    @Test
    void testLogin() {
        when(authService.login(any(AuthRequest.class))).thenReturn(authResponse);
        ResponseEntity<AuthResponse> response = authController.login(authRequest);
        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
        assertEquals("mock-jwt-token", response.getBody().getToken());
        
        verify(authService, times(1)).login(authRequest);
    }
}
 