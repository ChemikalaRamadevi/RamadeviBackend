package com.demo.Hotelbookingemanagement.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.Hotelbookingemanagement.entities.Booking;
import com.demo.Hotelbookingemanagement.entities.Hotel;
import com.demo.Hotelbookingemanagement.entities.User;
import com.demo.Hotelbookingemanagement.enums.BookingStatus;
import com.demo.Hotelbookingemanagement.exception.ResourceNotFoundException;
import com.demo.Hotelbookingemanagement.repository.BookingRepository;
import com.demo.Hotelbookingemanagement.repository.HotelRepository;
import com.demo.Hotelbookingemanagement.repository.UserRepository;

@Service
public class BookingService {

	@Autowired
	private HotelRepository hotelRepository;

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private BookingRepository bookingRepository;

	public Booking bookHotel(Booking booking) {
		// Fetch user from DB to avoid TransientObjectException
		if (booking.getUser() != null && booking.getUser().getId() != null) {
			User user = userRepository.findById(booking.getUser().getId())
					.orElseThrow(() -> new RuntimeException("User not found"));
			booking.setUser(user); // Set managed entity
		}

		return bookingRepository.save(booking);
	}

	public List<Booking> getAllBookings() {
		return bookingRepository.findAll();
	}

	public List<Booking> getBookingsByUser(Long userId) {
		return bookingRepository.findByHotelId(userId);
	}

	public Booking updateStatus(Long bookingId, BookingStatus status) {
		Booking booking = bookingRepository.findById(bookingId)
				.orElseThrow(() -> new ResourceNotFoundException("Booking not found"));
		booking.setStatus(status);
		return bookingRepository.save(booking);
	}
}
