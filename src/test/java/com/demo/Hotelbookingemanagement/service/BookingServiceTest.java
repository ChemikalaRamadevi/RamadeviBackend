package com.demo.Hotelbookingemanagement.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import com.demo.Hotelbookingemanagement.entities.Booking;
import com.demo.Hotelbookingemanagement.entities.User;
import com.demo.Hotelbookingemanagement.enums.BookingStatus;
import com.demo.Hotelbookingemanagement.exception.ResourceNotFoundException;
import com.demo.Hotelbookingemanagement.repository.BookingRepository;
import com.demo.Hotelbookingemanagement.repository.HotelRepository;
import com.demo.Hotelbookingemanagement.repository.UserRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

public class BookingServiceTest {

    @Mock private HotelRepository hotelRepository;
    @Mock private UserRepository userRepository;
    @Mock private BookingRepository bookingRepository;

    @InjectMocks private BookingService bookingService;

    private Booking booking;
    private User user;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);

        user = new User();
        user.setId(1L);

        booking = new Booking();
        booking.setId(1L);
        booking.setUser(user);
        booking.setCheckInDate(LocalDate.of(2023, 12, 20));
        booking.setCheckOutDate(LocalDate.of(2023, 12, 25));
        booking.setBookingDate(LocalDateTime.of(2023, 11, 5, 10, 30));
        booking.setStatus(BookingStatus.PENDING);
    }

    @Test
    public void testBookHotel_Success() {
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(bookingRepository.save(any(Booking.class))).thenReturn(booking);

        Booking saved = bookingService.bookHotel(booking);
        assertThat(saved).isNotNull();
        assertThat(saved.getUser()).isEqualTo(user);
        verify(userRepository).findById(1L);
        verify(bookingRepository).save(booking);
    }

    @Test
    public void testBookHotel_UserNotFound() {
        when(userRepository.findById(1L)).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class, () -> {
            bookingService.bookHotel(booking);
        });

        assertThat(ex.getMessage()).isEqualTo("User not found");
    }

    @Test
    public void testGetAllBookings() {
        when(bookingRepository.findAll()).thenReturn(List.of(booking));
        List<Booking> bookings = bookingService.getAllBookings();
        assertThat(bookings).containsExactly(booking);
    }

    @Test
    public void testGetBookingsByUser() {
        when(bookingRepository.findByHotelId(1L)).thenReturn(List.of(booking));
        List<Booking> bookings = bookingService.getBookingsByUser(1L);
        assertThat(bookings).containsExactly(booking);
    }

    @Test
    public void testUpdateStatus_Success() {
        when(bookingRepository.findById(1L)).thenReturn(Optional.of(booking));
        when(bookingRepository.save(any(Booking.class))).thenReturn(booking);

        Booking updated = bookingService.updateStatus(1L, BookingStatus.CONFIRMED);
        assertThat(updated.getStatus()).isEqualTo(BookingStatus.CONFIRMED);
    }

    @Test
    public void testUpdateStatus_NotFound() {
        when(bookingRepository.findById(99L)).thenReturn(Optional.empty());

        ResourceNotFoundException ex = assertThrows(ResourceNotFoundException.class, () -> {
            bookingService.updateStatus(99L, BookingStatus.CANCELLED);
        });

        assertThat(ex.getMessage()).isEqualTo("Booking not found");
    }
}
