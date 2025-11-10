package com.demo.Hotelbookingemanagement.exceptions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import com.demo.Hotelbookingemanagement.exception.ResourceNotFoundException;

public class ResourceNotFoundExeptionTest {

    @Test
    public void testExceptionMessage() {
        ResourceNotFoundException exception = new ResourceNotFoundException("Resource not found");
        assertThat(exception.getMessage()).isEqualTo("Resource not found");
    }

    @Test
    public void testThrowingException() {
        Exception thrown = assertThrows(ResourceNotFoundException.class, () -> {
            throw new ResourceNotFoundException("Hotel not found");
        });

        assertThat(thrown.getMessage()).isEqualTo("Hotel not found");
    }
}