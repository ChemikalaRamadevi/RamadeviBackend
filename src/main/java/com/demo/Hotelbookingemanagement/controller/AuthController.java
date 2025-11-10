package com.demo.Hotelbookingemanagement.controller;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.Hotelbookingemanagement.dto.AuthRequest;
import com.demo.Hotelbookingemanagement.dto.AuthResponse;
import com.demo.Hotelbookingemanagement.entities.User;
import com.demo.Hotelbookingemanagement.service.AuthService;

@RestController
@RequestMapping("/api/auth")
//@CrossOrigin(origins = "*")
public class AuthController {

	private static final Logger logger = LogManager.getLogger(AuthController.class);

	
	@Autowired
	private AuthService authService;

	@PostMapping("/register")
	public ResponseEntity<?> register(@RequestBody User user) {
	    logger.info("Registering user: " + user.getEmail());
	    try {
	        String message = authService.register(user);
	        return ResponseEntity.ok(message);
	    } catch (Exception e) {
	        logger.error("Error during registration: ", e);
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	                             .body("Registration failed: " + e.getMessage());
	    }
	}
	
	 
	// ✅ Login and generate JWT token
	@PostMapping("/login")
	public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest request) {
		logger.info("Login attempt for email: {}", request.getEmail());
		AuthResponse response = authService.login(request);
		return ResponseEntity.ok(response);
	}
}