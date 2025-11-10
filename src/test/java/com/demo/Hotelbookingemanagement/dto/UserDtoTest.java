package com.demo.Hotelbookingemanagement.dto;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UserDtoTest {

    @Test
    public void testAllArgsConstructorAndGetters() {
        Long id = 1L;
        String name = "John Doe";
        String email = "john@example.com";
        Long phone = 9876543210L;
        String role = "Admin";

        UserDto user = new UserDto(id, name, email, phone, role);

        assertEquals(id, user.getId());
        assertEquals(name, user.getName());
        assertEquals(email, user.getEmail());
        assertEquals(phone, user.getPhone());
        assertEquals(role, user.getRole());
    }

    @Test
    public void testNoArgsConstructorAndSetters() {
        UserDto user = new UserDto();

        user.setId(2L);
        user.setName("Jane Smith");
        user.setEmail("jane@example.com");
        user.setPhone(1234567890L);
        user.setRole("User");

        assertEquals(2L, user.getId());
        assertEquals("Jane Smith", user.getName());
        assertEquals("jane@example.com", user.getEmail());
        assertEquals(1234567890L, user.getPhone());
        assertEquals("User", user.getRole());
    }
}
