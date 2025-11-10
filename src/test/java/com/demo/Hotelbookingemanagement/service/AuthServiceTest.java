package com.demo.Hotelbookingemanagement.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

import com.demo.Hotelbookingemanagement.dto.AuthRequest;
import com.demo.Hotelbookingemanagement.dto.AuthResponse;
import com.demo.Hotelbookingemanagement.entities.User;
import com.demo.Hotelbookingemanagement.enums.Role;
import com.demo.Hotelbookingemanagement.repository.UserRepository;
import com.demo.Hotelbookingemanagement.security.JwtUtil;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;

public class AuthServiceTest {

    @Mock private UserRepository userRepository;
    @Mock private PasswordEncoder passwordEncoder;
    @Mock private AuthenticationManager authenticationManager;
    @Mock private JwtUtil jwtUtil;

    @InjectMocks private AuthService authService;

    private User user;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        user = new User(1L, "Rama Devi", "rama@example.com", "password123", Role.CUSTOMER, 9876543210L);
    }

    @Test
    public void testRegister_Success() {
        when(userRepository.existsByEmail(user.getEmail())).thenReturn(false);
        when(passwordEncoder.encode(user.getPassword())).thenReturn("encodedPassword");
        when(userRepository.save(any(User.class))).thenReturn(user);

        String result = authService.register(user);
        assertThat(result).isEqualTo("User registered successfully");
        verify(userRepository).save(user);
    }

    @Test
    public void testRegister_EmailAlreadyExists() {
        when(userRepository.existsByEmail(user.getEmail())).thenReturn(true);

        RuntimeException ex = assertThrows(RuntimeException.class, () -> {
            authService.register(user);
        });

        assertThat(ex.getMessage()).isEqualTo("Email already registered!");
    }

    @Test
    public void testLogin_Success() {
        AuthRequest request = new AuthRequest("rama@example.com", "password123");
        Authentication authentication = mock(Authentication.class);

        when(authenticationManager.authenticate(any(UsernamePasswordAuthenticationToken.class)))
            .thenReturn(authentication);
        when(jwtUtil.generateToken(authentication)).thenReturn("mocked-jwt-token");

        AuthResponse response = authService.login(request);

        assertThat(response).isNotNull();
        assertThat(response.getToken()).isEqualTo("mocked-jwt-token");
    }
}