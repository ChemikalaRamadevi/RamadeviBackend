package com.demo.Hotelbookingemanagement.entities;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDateTime;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.demo.Hotelbookingemanagement.enums.PaymentStatus;

public class PaymentTest {

    private Payment payment;
    private Booking booking;

    @BeforeEach
    public void setUp() {
        booking = new Booking(); // Assuming Booking has a default constructor

        payment = new Payment(
            1L,
            "TXN123456",
            2500.75,
            LocalDateTime.of(2023, 11, 1, 14, 30),
            PaymentStatus.SUCCESS,
            booking
        );
    }

    @Test
    public void testConstructorAndGetters() {
        assertThat(payment.getId()).isEqualTo(1L);
        assertThat(payment.getTransactionId()).isEqualTo("TXN123456");
        assertThat(payment.getAmount()).isEqualTo(2500.75);
        assertThat(payment.getPaymentDate()).isEqualTo(LocalDateTime.of(2023, 11, 1, 14, 30));
        assertThat(payment.getStatus()).isEqualTo(PaymentStatus.SUCCESS);
        assertThat(payment.getBooking()).isEqualTo(booking);
    }

    @Test
    public void testSetters() {
        Booking newBooking = new Booking();

        payment.setTransactionId("TXN654321");
        payment.setAmount(3000.00);
        payment.setPaymentDate(LocalDateTime.of(2023, 12, 5, 10, 0));
        payment.setStatus(PaymentStatus.FAILED);
        payment.setBooking(newBooking);

        assertThat(payment.getTransactionId()).isEqualTo("TXN654321");
        assertThat(payment.getAmount()).isEqualTo(3000.00);
        assertThat(payment.getPaymentDate()).isEqualTo(LocalDateTime.of(2023, 12, 5, 10, 0));
        assertThat(payment.getStatus()).isEqualTo(PaymentStatus.FAILED);
        assertThat(payment.getBooking()).isEqualTo(newBooking);
    }
}