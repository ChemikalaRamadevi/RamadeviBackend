package com.demo.Hotelbookingemanagement.controllers;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import com.demo.Hotelbookingemanagement.controller.BookingController;
import com.demo.Hotelbookingemanagement.dto.BookingDto;
import com.demo.Hotelbookingemanagement.entities.Booking;
import com.demo.Hotelbookingemanagement.entities.Hotel;
import com.demo.Hotelbookingemanagement.entities.User;
import com.demo.Hotelbookingemanagement.enums.BookingStatus;
import com.demo.Hotelbookingemanagement.service.BookingService;
public class BookingControllerTest {
    @Mock
    private BookingService bookingService;
    @InjectMocks
    private BookingController bookingController;
    private Booking booking;
    private User user;
    private Hotel hotel;
    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        user = new User();
        user.setId(1L);
        hotel = new Hotel();
        hotel.setId(2L);
        booking = new Booking();
        booking.setId(100L);
        booking.setUser(user);
        booking.setHotel(hotel);
        booking.setCheckInDate(LocalDate.of(2025, 11, 10));
        booking.setCheckOutDate(LocalDate.of(2025, 11, 12));
        booking.setNumberOfGuests(2);
        booking.setNumberOfRooms(1);
        booking.setStatus(BookingStatus.CONFIRMED);
        booking.setTotalAmount(3000.0);
        booking.setBookingDate(LocalDateTime.now());
    }
    @Test
    void testBookHotel() {
        when(bookingService.bookHotel(any(Booking.class))).thenReturn(booking);
        ResponseEntity<BookingDto> response = bookingController.bookHotel(booking);
        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
        BookingDto dto = response.getBody();
        assertNotNull(dto);
        assertEquals(booking.getId(), dto.getId());
        assertEquals(booking.getCheckInDate(), dto.getCheckInDate());
        assertEquals(booking.getCheckOutDate(), dto.getCheckOutDate());
        assertEquals(booking.getNumberOfGuests(), dto.getNumberOfGuests());
        assertEquals(booking.getNumberOfRooms(), dto.getNumberOfRooms());
        assertEquals(booking.getStatus(), dto.getStatus());
        assertEquals(booking.getTotalAmount(), dto.getTotalAmount());
        assertEquals(booking.getBookingDate(), dto.getBookingDate());
        verify(bookingService, times(1)).bookHotel(booking);
    }
    @Test
    void testGetAllBookings() {
        when(bookingService.getAllBookings()).thenReturn(Arrays.asList(booking));
        ResponseEntity<List<BookingDto>> response = bookingController.getAllBookings();
        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
        assertEquals(1, response.getBody().size());
        BookingDto dto = response.getBody().get(0);
        assertEquals(booking.getId(), dto.getId());
        verify(bookingService, times(1)).getAllBookings();
    }
    @Test
    void testGetBookingsByUser() {
        when(bookingService.getBookingsByUser(1L)).thenReturn(Arrays.asList(booking));
        ResponseEntity<List<BookingDto>> response = bookingController.getBookingsByUser(1L);
        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
        assertEquals(1, response.getBody().size());
        BookingDto dto = response.getBody().get(0);
        assertEquals(booking.getId(), dto.getId());
        verify(bookingService, times(1)).getBookingsByUser(1L);
    }
    @Test
    void testUpdateStatus() {
        booking.setStatus(BookingStatus.CANCELLED);
        when(bookingService.updateStatus(100L, BookingStatus.CANCELLED)).thenReturn(booking);
        ResponseEntity<Booking> response = bookingController.updateStatus(100L, BookingStatus.CANCELLED);
        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
        assertEquals(BookingStatus.CANCELLED, response.getBody().getStatus());
        verify(bookingService, times(1)).updateStatus(100L, BookingStatus.CANCELLED);
    }
}
 