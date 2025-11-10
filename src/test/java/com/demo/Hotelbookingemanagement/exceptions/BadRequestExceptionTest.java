package com.demo.Hotelbookingemanagement.exceptions;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.demo.Hotelbookingemanagement.exception.BadRequestException;

class BadRequestExceptionTest {

    @Test
    void testExceptionMessage() {
        String errorMessage = "Invalid booking request";
        BadRequestException exception = new BadRequestException(errorMessage);

        assertEquals(errorMessage, exception.getMessage());
    }

    @Test
    void testExceptionIsRuntimeException() {
        BadRequestException exception = new BadRequestException("Bad request");
        assertTrue(exception instanceof RuntimeException);
    }
}