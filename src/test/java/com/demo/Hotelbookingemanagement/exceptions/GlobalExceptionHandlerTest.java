package com.demo.Hotelbookingemanagement.exceptions;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.demo.Hotelbookingemanagement.exception.BadRequestException;
import com.demo.Hotelbookingemanagement.exception.GlobalExceptionHandler;
import com.demo.Hotelbookingemanagement.exception.IllegalOperationException;
import com.demo.Hotelbookingemanagement.exception.ResourceNotFoundException;
class GlobalExceptionHandlerTest {
    private GlobalExceptionHandler exceptionHandler;
    @BeforeEach
    void setUp() {
        exceptionHandler = new GlobalExceptionHandler();
    }
    @Test
    void testHandleNotFound() {
        ResourceNotFoundException ex = new ResourceNotFoundException("Resource not found");
        ResponseEntity<String> response = exceptionHandler.handleNotFound(ex);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertEquals("Resource not found", response.getBody());
    }
    @Test
    void testHandleBadRequest() {
        BadRequestException ex = new BadRequestException("Bad request");
        ResponseEntity<String> response = exceptionHandler.handleBadRequest(ex);
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals("Bad request", response.getBody());
    }
    @Test
    void testHandleIllegalOperationException() {
        IllegalOperationException ex = new IllegalOperationException("Illegal operation");
        ResponseEntity<String> response = exceptionHandler.handleIllegalOperationException(ex);
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals("Illegal operation", response.getBody());
    }
    @Test
    void testHandleAll() {
        Exception ex = new Exception("Internal error");
        ResponseEntity<String> response = exceptionHandler.handleAll(ex);
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertEquals("Internal error", response.getBody());
    }
}
 