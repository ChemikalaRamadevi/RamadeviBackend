package com.demo.Hotelbookingemanagement.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.Hotelbookingemanagement.dto.PaymentDto;
import com.demo.Hotelbookingemanagement.entities.Payment;
import com.demo.Hotelbookingemanagement.service.PaymentService;

@RestController
@RequestMapping("/api/payments")
//@CrossOrigin(origins = "*")
public class PaymentController {

	private static final Logger logger = LogManager.getLogger(PaymentController.class);

	@Autowired
	private PaymentService paymentService;

	// ✅ Make a payment

	@PostMapping
	public ResponseEntity<PaymentDto> makePayment(@RequestBody Payment payment) {
	    logger.info("Processing payment for booking ID: {}", 
	        payment.getBooking() != null ? payment.getBooking().getId() : "null");

	    Payment savedPayment = paymentService.makePayment(payment);

	    PaymentDto response = new PaymentDto(
	        savedPayment.getId(),
	        savedPayment.getTransactionId(),
	        savedPayment.getAmount(),
	        savedPayment.getPaymentDate(),
	        savedPayment.getStatus()
	    );

	    return ResponseEntity.ok(response);
	}

	// ✅ Get all payments (DTO response)
	@GetMapping
	public ResponseEntity<List<PaymentDto>> getAllPayments() {
		logger.info("Fetching all payments");

		List<Payment> payments = paymentService.getAllPayments();

		List<PaymentDto> response = payments.stream().map(
				p -> new PaymentDto(p.getId(), p.getTransactionId(), p.getAmount(), p.getPaymentDate(), p.getStatus()))
				.collect(Collectors.toList());

		return ResponseEntity.ok(response);
	}
}