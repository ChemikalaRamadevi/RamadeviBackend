package com.demo.Hotelbookingemanagement.service;
 
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.Hotelbookingemanagement.entities.Hotel;
import com.demo.Hotelbookingemanagement.entities.Review;
import com.demo.Hotelbookingemanagement.entities.User;
import com.demo.Hotelbookingemanagement.repository.HotelRepository;
import com.demo.Hotelbookingemanagement.repository.ReviewRepository;
import com.demo.Hotelbookingemanagement.repository.UserRepository;
 
@Service
public class ReviewService {
 
	@Autowired
	private HotelRepository hotelRepository;

	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private ReviewRepository reviewRepository;

	public Review addReview(Review review) {
	    // Manually map hotel
	    if (review.getHotel() != null && review.getHotel().getId() != null) {
	        Hotel hotel = hotelRepository.findById(review.getHotel().getId())
	            .orElseThrow(() -> new RuntimeException("Hotel not found with id: " + review.getHotel().getId()));
	        review.setHotel(hotel);
	    }

	    // Manually map user
	    if (review.getUser() != null && review.getUser().getId() != null) {
	        User user = userRepository.findById(review.getUser().getId())
	            .orElseThrow(() -> new RuntimeException("User not found with id: " + review.getUser().getId()));
	        review.setUser(user);
	    }

	    return reviewRepository.save(review);
	}
 
    public List<Review> getReviewsByHotel(Long hotelId) {
        return reviewRepository.findByHotelId(hotelId);
    }
}
 