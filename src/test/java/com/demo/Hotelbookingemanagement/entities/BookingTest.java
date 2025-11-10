package com.demo.Hotelbookingemanagement.entities;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.demo.Hotelbookingemanagement.enums.BookingStatus;

public class BookingTest {

    private Booking booking;
    private Hotel hotel;
    private User user;

    @BeforeEach
    public void setUp() {
        hotel = new Hotel(); // Assuming Hotel has a default constructor
        user = new User();   // Assuming User has a default constructor

        booking = new Booking(
            1L,
            LocalDate.of(2023, 12, 20),
            LocalDate.of(2023, 12, 25),
            2,
            1,
            BookingStatus.CONFIRMED,
            7500.0,
            LocalDateTime.of(2023, 11, 5, 10, 30),
            hotel,
            user
        );
    }

    @Test
    public void testConstructorAndGetters() {
        assertThat(booking.getId()).isEqualTo(1L);
        assertThat(booking.getCheckInDate()).isEqualTo(LocalDate.of(2023, 12, 20));
        assertThat(booking.getCheckOutDate()).isEqualTo(LocalDate.of(2023, 12, 25));
        assertThat(booking.getNumberOfGuests()).isEqualTo(2);
        assertThat(booking.getNumberOfRooms()).isEqualTo(1);
        assertThat(booking.getStatus()).isEqualTo(BookingStatus.CONFIRMED);
        assertThat(booking.getTotalAmount()).isEqualTo(7500.0);
        assertThat(booking.getBookingDate()).isEqualTo(LocalDateTime.of(2023, 11, 5, 10, 30));
        assertThat(booking.getHotel()).isEqualTo(hotel);
        assertThat(booking.getUser()).isEqualTo(user);
    }

    @Test
    public void testSetters() {
        Hotel newHotel = new Hotel();
        User newUser = new User();

        booking.setCheckInDate(LocalDate.of(2023, 12, 22));
        booking.setCheckOutDate(LocalDate.of(2023, 12, 27));
        booking.setNumberOfGuests(3);
        booking.setNumberOfRooms(2);
        booking.setStatus(BookingStatus.CANCELLED);
        booking.setTotalAmount(9000.0);
        booking.setBookingDate(LocalDateTime.of(2023, 11, 6, 12, 0));
        booking.setHotel(newHotel);
        booking.setUser(newUser);

        assertThat(booking.getCheckInDate()).isEqualTo(LocalDate.of(2023, 12, 22));
        assertThat(booking.getCheckOutDate()).isEqualTo(LocalDate.of(2023, 12, 27));
        assertThat(booking.getNumberOfGuests()).isEqualTo(3);
        assertThat(booking.getNumberOfRooms()).isEqualTo(2);
        assertThat(booking.getStatus()).isEqualTo(BookingStatus.CANCELLED);
        assertThat(booking.getTotalAmount()).isEqualTo(9000.0);
        assertThat(booking.getBookingDate()).isEqualTo(LocalDateTime.of(2023, 11, 6, 12, 0));
        assertThat(booking.getHotel()).isEqualTo(newHotel);
        assertThat(booking.getUser()).isEqualTo(newUser);
    }

    @Test
    public void testDefaultConstructor() {
        Booking emptyBooking = new Booking();
        assertThat(emptyBooking).isNotNull();
    }
}