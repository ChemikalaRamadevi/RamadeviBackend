package com.demo.Hotelbookingemanagement.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.demo.Hotelbookingemanagement.dto.BookingDto;
import com.demo.Hotelbookingemanagement.entities.Booking;
import com.demo.Hotelbookingemanagement.enums.BookingStatus;
import com.demo.Hotelbookingemanagement.service.BookingService;

@RestController
@RequestMapping("/api/bookings")
//@CrossOrigin(origins = "*")
public class BookingController {

    private static final Logger logger = LogManager.getLogger(BookingController.class);

    @Autowired
    private BookingService bookingService;

    // ✅ Create a booking

    @PostMapping
    public ResponseEntity<BookingDto> bookHotel(@RequestBody Booking booking) {
        logger.info("Creating booking for user ID: {}, hotel ID: {}",
            booking.getUser() != null ? booking.getUser().getId() : null,
            booking.getHotel() != null ? booking.getHotel().getId() : null);

        Booking savedBooking = bookingService.bookHotel(booking);

        BookingDto response = new BookingDto(
            savedBooking.getId(),
            savedBooking.getCheckInDate(),
            savedBooking.getCheckOutDate(),
          savedBooking.getNumberOfGuests(),
            savedBooking.getNumberOfRooms(),
            savedBooking.getStatus(),
            savedBooking.getTotalAmount(),
            savedBooking.getBookingDate()
        );

        return ResponseEntity.ok(response);
    }

    // ✅ Get all bookings (DTO response)
    @GetMapping
    public ResponseEntity<List<BookingDto>> getAllBookings() {
        logger.info("Fetching all bookings");

        List<Booking> bookings = bookingService.getAllBookings();

        List<BookingDto> response = bookings.stream()
            .map(b -> new BookingDto(
                b.getId(),
                b.getCheckInDate(),
                b.getCheckOutDate(),
               
                b.getNumberOfGuests(),
                b.getNumberOfRooms(),
                b.getStatus(),
                b.getTotalAmount(),
                b.getBookingDate()
            ))
            .collect(Collectors.toList());

        return ResponseEntity.ok(response);
    }

    // ✅ Get bookings by user ID (DTO response)
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<BookingDto>> getBookingsByUser(@PathVariable Long userId) {
        logger.info("Fetching bookings for user ID: {}", userId);

        List<Booking> bookings = bookingService.getBookingsByUser(userId);

        List<BookingDto> response = bookings.stream()
            .map(b -> new BookingDto(
                b.getId(),
                b.getCheckInDate(),
                b.getCheckOutDate(),
                b.getNumberOfGuests(),
                
                b.getNumberOfRooms(),
                b.getStatus(),
                b.getTotalAmount(),
                b.getBookingDate()
            ))
            .collect(Collectors.toList());

        return ResponseEntity.ok(response);
    }

    // ✅ Update booking status
    @PutMapping("/{id}/status")
    public ResponseEntity<Booking> updateStatus(@PathVariable Long id, @RequestParam BookingStatus status) {
        logger.info("Updating booking status for ID: {} to {}", id, status);
        Booking updatedBooking = bookingService.updateStatus(id, status);
        return ResponseEntity.ok(updatedBooking);
    }
}