package com.demo.Hotelbookingemanagement.service;

import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.Hotelbookingemanagement.entities.Facility;
import com.demo.Hotelbookingemanagement.entities.Hotel;
import com.demo.Hotelbookingemanagement.entities.Location;
import com.demo.Hotelbookingemanagement.entities.User;
import com.demo.Hotelbookingemanagement.exception.ResourceNotFoundException;
import com.demo.Hotelbookingemanagement.repository.FacilityRepository;
import com.demo.Hotelbookingemanagement.repository.HotelRepository;
import com.demo.Hotelbookingemanagement.repository.LocationRepository;
import com.demo.Hotelbookingemanagement.repository.UserRepository;

@Service
public class HotelService {

	@Autowired
	private LocationRepository locationRepository;

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private FacilityRepository facilityRepository;
	
	@Autowired
	private HotelRepository hotelRepository;

	public Hotel addHotel(Hotel hotel) {
	    // Fetch and set Location
	    if (hotel.getLocation() != null && hotel.getLocation().getId() != null) {
	        Location location = locationRepository.findById(hotel.getLocation().getId())
	            .orElseThrow(() -> new RuntimeException("Location not found"));
	        hotel.setLocation(location);
	    }

	    // Fetch and set Owner
	    if (hotel.getUser() != null && hotel.getUser().getId() != null) {
	        User user = userRepository.findById(hotel.getUser().getId())
	            .orElseThrow(() -> new RuntimeException("User not found"));
	        hotel.setUser(user);
	    }

	    // Fetch and set Facilities
	    Set<Facility> inputFacilities = hotel.getFacilities();
	    if (inputFacilities != null && !inputFacilities.isEmpty()) {
	        Set<Facility> managedFacilities = inputFacilities.stream()
	            .map(facility -> facilityRepository.findById(facility.getId())
	                .orElseThrow(() -> new RuntimeException("Facility not found with id: " + facility.getId())))
	            .collect(Collectors.toSet());
	        hotel.setFacilities(managedFacilities);
	    } else {
	        hotel.setFacilities(Collections.emptySet());
	    }

	    return hotelRepository.save(hotel);
	}

	public List<Hotel> getHotelsByCity(String city) {
		return hotelRepository.findByLocationCityContainingIgnoreCase(city);
	}

	public Hotel getHotelById(Long id) {
		return hotelRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Hotel not found"));
	}

	

	public List<Hotel> getAllHotels() {
		return hotelRepository.findAll();
	}

}
