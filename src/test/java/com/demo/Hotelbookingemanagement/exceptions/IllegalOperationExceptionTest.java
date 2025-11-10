package com.demo.Hotelbookingemanagement.exceptions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import com.demo.Hotelbookingemanagement.exception.IllegalOperationException;

public class IllegalOperationExceptionTest {

    @Test
    public void testExceptionMessage() {
        IllegalOperationException exception = new IllegalOperationException("Operation not allowed");
        assertThat(exception.getMessage()).isEqualTo("Operation not allowed");
    }

    @Test
    public void testThrowingException() {
        Exception thrown = assertThrows(IllegalOperationException.class, () -> {
            throw new IllegalOperationException("Cannot delete active booking");
        });

        assertThat(thrown.getMessage()).isEqualTo("Cannot delete active booking");
    }
}