package com.demo.Hotelbookingemanagement.controllers;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import com.demo.Hotelbookingemanagement.controller.PaymentController;
import com.demo.Hotelbookingemanagement.dto.PaymentDto;
import com.demo.Hotelbookingemanagement.entities.Booking;
import com.demo.Hotelbookingemanagement.entities.Payment;
import com.demo.Hotelbookingemanagement.enums.PaymentStatus;
import com.demo.Hotelbookingemanagement.service.PaymentService;
public class PaymentControllerTest {
    @Mock
    private PaymentService paymentService;
    @InjectMocks
    private PaymentController paymentController;
    private Payment payment;
    private Booking booking;
    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        booking = new Booking();
        booking.setId(1L);
        payment = new Payment();
        payment.setId(100L);
        payment.setTransactionId("TXN123456");
        payment.setAmount(2500.00);
        payment.setPaymentDate(LocalDateTime.now());
       payment.setStatus(PaymentStatus.SUCCESS);
        payment.setBooking(booking);
    }
    @Test
    void testMakePayment() {
        when(paymentService.makePayment(any(Payment.class))).thenReturn(payment);
        ResponseEntity<PaymentDto> response = paymentController.makePayment(payment);
        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
        PaymentDto dto = response.getBody();
        assertNotNull(dto);
        assertEquals(payment.getId(), dto.getId());
        assertEquals(payment.getTransactionId(), dto.getTransactionId());
        assertEquals(payment.getAmount(), dto.getAmount());
        assertEquals(payment.getPaymentDate(), dto.getPaymentDate());
        assertEquals(payment.getStatus(), dto.getStatus());
        verify(paymentService, times(1)).makePayment(payment);
    }
    @Test
    void testGetAllPayments() {
        when(paymentService.getAllPayments()).thenReturn(Arrays.asList(payment));
        ResponseEntity<List<PaymentDto>> response = paymentController.getAllPayments();
        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
        assertEquals(1, response.getBody().size());
        PaymentDto dto = response.getBody().get(0);
        assertEquals(payment.getId(), dto.getId());
        assertEquals(payment.getTransactionId(), dto.getTransactionId());
        assertEquals(payment.getAmount(), dto.getAmount());
        assertEquals(payment.getPaymentDate(), dto.getPaymentDate());
        assertEquals(payment.getStatus(), dto.getStatus());
        verify(paymentService, times(1)).getAllPayments();
    }
}
 