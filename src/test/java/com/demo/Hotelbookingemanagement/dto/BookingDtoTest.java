package com.demo.Hotelbookingemanagement.dto;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.demo.Hotelbookingemanagement.enums.BookingStatus;

public class BookingDtoTest {

    private BookingDto bookingDto;

    @BeforeEach
    public void setUp() {
        bookingDto = new BookingDto(
            1L,
            LocalDate.of(2023, 12, 20),
            LocalDate.of(2023, 12, 25),
            2,
            1,
            BookingStatus.CONFIRMED,
            7500.0,
            LocalDateTime.of(2023, 11, 5, 10, 30)
        );
    }

    @Test
    public void testConstructorAndGetters() {
        assertThat(bookingDto.getId()).isEqualTo(1L);
        assertThat(bookingDto.getCheckInDate()).isEqualTo(LocalDate.of(2023, 12, 20));
        assertThat(bookingDto.getCheckOutDate()).isEqualTo(LocalDate.of(2023, 12, 25));
        assertThat(bookingDto.getNumberOfGuests()).isEqualTo(2);
        assertThat(bookingDto.getNumberOfRooms()).isEqualTo(1);
        assertThat(bookingDto.getStatus()).isEqualTo(BookingStatus.CONFIRMED);
        assertThat(bookingDto.getTotalAmount()).isEqualTo(7500.0);
        assertThat(bookingDto.getBookingDate()).isEqualTo(LocalDateTime.of(2023, 11, 5, 10, 30));
    }

    @Test
    public void testSetters() {
        bookingDto.setId(2L);
        bookingDto.setCheckInDate(LocalDate.of(2023, 12, 22));
        bookingDto.setCheckOutDate(LocalDate.of(2023, 12, 27));
        bookingDto.setNumberOfGuests(3);
        bookingDto.setNumberOfRooms(2);
        bookingDto.setStatus(BookingStatus.CANCELLED);
        bookingDto.setTotalAmount(9000.0);
        bookingDto.setBookingDate(LocalDateTime.of(2023, 11, 6, 12, 0));

        assertThat(bookingDto.getId()).isEqualTo(2L);
        assertThat(bookingDto.getCheckInDate()).isEqualTo(LocalDate.of(2023, 12, 22));
        assertThat(bookingDto.getCheckOutDate()).isEqualTo(LocalDate.of(2023, 12, 27));
        assertThat(bookingDto.getNumberOfGuests()).isEqualTo(3);
        assertThat(bookingDto.getNumberOfRooms()).isEqualTo(2);
        assertThat(bookingDto.getStatus()).isEqualTo(BookingStatus.CANCELLED);
        assertThat(bookingDto.getTotalAmount()).isEqualTo(9000.0);
        assertThat(bookingDto.getBookingDate()).isEqualTo(LocalDateTime.of(2023, 11, 6, 12, 0));
    }

    @Test
    public void testDefaultConstructor() {
        BookingDto emptyDto = new BookingDto();
        assertThat(emptyDto).isNotNull();
    }
}