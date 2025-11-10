package com.demo.Hotelbookingemanagement.dto;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDateTime;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.demo.Hotelbookingemanagement.enums.PaymentStatus;

public class PaymentDtoTest {

    private PaymentDto paymentDto;

    @BeforeEach
    public void setUp() {
        paymentDto = new PaymentDto(
            1L,
            "TXN123456",
            2500.75,
            LocalDateTime.of(2023, 11, 5, 10, 30),
            PaymentStatus.SUCCESS
        );
    }

    @Test
    public void testConstructorAndGetters() {
        assertThat(paymentDto.getId()).isEqualTo(1L);
        assertThat(paymentDto.getTransactionId()).isEqualTo("TXN123456");
        assertThat(paymentDto.getAmount()).isEqualTo(2500.75);
        assertThat(paymentDto.getPaymentDate()).isEqualTo(LocalDateTime.of(2023, 11, 5, 10, 30));
        assertThat(paymentDto.getStatus()).isEqualTo(PaymentStatus.SUCCESS);
    }

    @Test
    public void testSetters() {
        paymentDto.setId(2L);
        paymentDto.setTransactionId("TXN654321");
        paymentDto.setAmount(3000.00);
        paymentDto.setPaymentDate(LocalDateTime.of(2023, 11, 6, 12, 0));
        paymentDto.setStatus(PaymentStatus.FAILED);

        assertThat(paymentDto.getId()).isEqualTo(2L);
        assertThat(paymentDto.getTransactionId()).isEqualTo("TXN654321");
        assertThat(paymentDto.getAmount()).isEqualTo(3000.00);
        assertThat(paymentDto.getPaymentDate()).isEqualTo(LocalDateTime.of(2023, 11, 6, 12, 0));
        assertThat(paymentDto.getStatus()).isEqualTo(PaymentStatus.FAILED);
    }

    @Test
    public void testDefaultConstructor() {
        PaymentDto emptyDto = new PaymentDto();
        assertThat(emptyDto).isNotNull();
    }
}