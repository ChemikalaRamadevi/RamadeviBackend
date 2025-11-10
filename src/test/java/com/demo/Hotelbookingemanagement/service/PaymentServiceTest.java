package com.demo.Hotelbookingemanagement.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import com.demo.Hotelbookingemanagement.entities.Booking;
import com.demo.Hotelbookingemanagement.entities.Payment;
import com.demo.Hotelbookingemanagement.enums.PaymentStatus;
import com.demo.Hotelbookingemanagement.repository.BookingRepository;
import com.demo.Hotelbookingemanagement.repository.PaymentRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

public class PaymentServiceTest {

    @Mock
    private BookingRepository bookingRepository;

    @Mock
    private PaymentRepository paymentRepository;

    @InjectMocks
    private PaymentService paymentService;

    private Payment payment;
    private Booking booking;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);

        booking = new Booking();
        booking.setId(1L);

        payment = new Payment();
        payment.setId(1L);
        payment.setTransactionId("TXN123");
        payment.setAmount(2500.0);
        payment.setBooking(booking);
    }

    @Test
    public void testMakePayment_Success() {
        when(bookingRepository.findById(1L)).thenReturn(Optional.of(booking));
        when(paymentRepository.save(any(Payment.class))).thenReturn(payment);

        Payment result = paymentService.makePayment(payment);

        assertThat(result).isNotNull();
        assertThat(result.getStatus()).isEqualTo(PaymentStatus.SUCCESS);
        verify(bookingRepository).findById(1L);
        verify(paymentRepository).save(payment);
    }

    @Test
    public void testMakePayment_BookingNotFound() {
        when(bookingRepository.findById(1L)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            paymentService.makePayment(payment);
        });

        assertThat(exception.getMessage()).isEqualTo("Booking not found with id: 1");
    }

    @Test
    public void testGetAllPayments() {
        when(paymentRepository.findAll()).thenReturn(Arrays.asList(payment));

        List<Payment> payments = paymentService.getAllPayments();

        assertThat(payments).isNotEmpty();
        assertThat(payments.get(0).getTransactionId()).isEqualTo("TXN123");
        verify(paymentRepository).findAll();
    }
}