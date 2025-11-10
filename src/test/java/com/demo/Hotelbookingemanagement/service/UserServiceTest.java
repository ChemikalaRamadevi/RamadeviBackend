package com.demo.Hotelbookingemanagement.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Arrays;
import java.util.Optional;

import com.demo.Hotelbookingemanagement.entities.User;
import com.demo.Hotelbookingemanagement.enums.Role;
import com.demo.Hotelbookingemanagement.repository.UserRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.mockito.Mockito.*;

public class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    private User user;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        user = new User(1L, "Rama Devi", "rama@example.com", "password123", Role.CUSTOMER, 9876543210L);
    }

    @Test
    public void testUpdateUser_Success() {
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(userRepository.save(any(User.class))).thenReturn(user);

        User updated = new User();
        updated.setName("Updated Name");
        updated.setEmail("updated@example.com");
        updated.setPassword("newpass");
        updated.setPhone(1234567890L);
        updated.setRole(Role.ADMIN);

        User result = userService.updateUser(1L, updated);

        assertThat(result.getName()).isEqualTo("Updated Name");
        assertThat(result.getEmail()).isEqualTo("updated@example.com");
        assertThat(result.getPassword()).isEqualTo("newpass");
        assertThat(result.getPhone()).isEqualTo(1234567890L);
        assertThat(result.getRole()).isEqualTo(Role.ADMIN);
    }

    @Test
    public void testUpdateUser_UserNotFound() {
        when(userRepository.findById(99L)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            userService.updateUser(99L, user);
        });

        assertThat(exception.getMessage()).isEqualTo("User not found with id: 99");
    }

    @Test
    public void testGetUserById_Success() {
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        User result = userService.getUserById(1L);
        assertThat(result).isEqualTo(user);
    }

    @Test
    public void testGetUserById_NotFound() {
        when(userRepository.findById(99L)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            userService.getUserById(99L);
        });

        assertThat(exception.getMessage()).isEqualTo("User not found with id: 99");
    }

    @Test
    public void testGetUserByEmail_Success() {
        when(userRepository.findByEmail("rama@example.com")).thenReturn(user);
        User result = userService.getUserByEmail("rama@example.com");
        assertThat(result).isEqualTo(user);
    }

    @Test
    public void testGetUserByEmail_NotFound() {
        when(userRepository.findByEmail("unknown@example.com")).thenReturn(null);

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            userService.getUserByEmail("unknown@example.com");
        });

        assertThat(exception.getMessage()).isEqualTo("User not found with email: unknown@example.com");
    }

    @Test
    public void testGetAllUsers() {
        when(userRepository.findAll()).thenReturn(Arrays.asList(user));
        assertThat(userService.getAllUsers()).containsExactly(user);
    }
}