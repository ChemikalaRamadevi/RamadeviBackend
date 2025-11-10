package com.demo.Hotelbookingemanagement.controllers;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import com.demo.Hotelbookingemanagement.controller.UserController;
import com.demo.Hotelbookingemanagement.dto.UserDto;
import com.demo.Hotelbookingemanagement.entities.User;
import com.demo.Hotelbookingemanagement.enums.Role;
import com.demo.Hotelbookingemanagement.service.UserService;
public class UserControllerTest {
    @Mock
    private UserService userService;
    @InjectMocks
    private UserController userController;
    private User user;
    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        user = new User();
        user.setId(1L);
        user.setName("John Doe");
        user.setEmail("john@example.com");
        user.setPhone(9876543210l);
        user.setRole(Role.CUSTOMER);
        when(userService.updateUser(1L, user)).thenReturn(user);
    }
     
    @Test
    void testGetUserByEmail() {
        when(userService.getUserByEmail("john@example.com")).thenReturn(user);
        ResponseEntity<User> response = userController.getUserByEmail("john@example.com");
        assertEquals(200, response.getStatusCodeValue());
        assertEquals(user, response.getBody());
        verify(userService, times(1)).getUserByEmail("john@example.com");
    }
    @Test
    void testGetUserById() {
        when(userService.getUserById(1L)).thenReturn(user);

        ResponseEntity<UserDto> response = userController.getUserById(1L);

        assertEquals(200, response.getStatusCodeValue());

        UserDto dto = response.getBody();
        assertNotNull(dto);
        assertEquals(user.getId(), dto.getId());
        assertEquals(user.getName(), dto.getName());
        assertEquals(user.getEmail(), dto.getEmail());
       assertEquals(user.getPhone(), dto.getPhone());
        assertEquals(user.getRole().name(), dto.getRole());

        verify(userService, times(1)).getUserById(1L);
    }
    @Test
    void testGetAllUsers() {
        User user2 = new User();
        user2.setId(2L);
        user2.setName("Jane Smith");
        user2.setEmail("jane@example.com");
        user2.setPhone(9123456789l);
        user2.setRole(Role.ADMIN);
        List<User> users = Arrays.asList(user, user2);
        when(userService.getAllUsers()).thenReturn(users);
        ResponseEntity<List<UserDto>> response = userController.getAllUsers();
        assertEquals(200, response.getStatusCodeValue());
        List<UserDto> dtos = response.getBody();
        assertNotNull(dtos);
        assertEquals(2, dtos.size());
        assertEquals("John Doe", dtos.get(0).getName());
        assertEquals("Jane Smith", dtos.get(1).getName());
        verify(userService, times(1)).getAllUsers();
    }
}
 