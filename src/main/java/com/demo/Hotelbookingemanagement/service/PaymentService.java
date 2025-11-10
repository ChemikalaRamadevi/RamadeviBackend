package com.demo.Hotelbookingemanagement.service;
 

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.Hotelbookingemanagement.entities.Booking;
import com.demo.Hotelbookingemanagement.entities.Payment;
import com.demo.Hotelbookingemanagement.enums.PaymentStatus;
import com.demo.Hotelbookingemanagement.repository.BookingRepository;
import com.demo.Hotelbookingemanagement.repository.PaymentRepository;
 
@Service
public class PaymentService {
 
	@Autowired
	private BookingRepository bookingRepository;
	
	@Autowired
	private PaymentRepository paymentRepository;

	public Payment makePayment(Payment payment) {
	    payment.setStatus(PaymentStatus.SUCCESS);

	    // Manually map booking
	    if (payment.getBooking() != null && payment.getBooking().getId() != null) {
	        Booking booking = bookingRepository.findById(payment.getBooking().getId())
	            .orElseThrow(() -> new RuntimeException("Booking not found with id: " + payment.getBooking().getId()));
	        payment.setBooking(booking);
	    }

	    return paymentRepository.save(payment);
	}
 
    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }
}
 