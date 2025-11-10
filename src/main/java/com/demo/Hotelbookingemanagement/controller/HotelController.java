package com.demo.Hotelbookingemanagement.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.demo.Hotelbookingemanagement.entities.Hotel;
import com.demo.Hotelbookingemanagement.service.HotelService;
import com.demo.Hotelbookingemanagement.dto.HotelDto;

@RestController
@RequestMapping("/api/hotels")
//@CrossOrigin(origins = "*")
public class HotelController {

    private static final Logger logger = LogManager.getLogger(HotelController.class);

    @Autowired
    private HotelService hotelService;

  
    @PostMapping
    public ResponseEntity<HotelDto> addHotel(@RequestBody Hotel hotel) {
        logger.info("Adding hotel: {}", hotel.getName());

        Hotel savedHotel = hotelService.addHotel(hotel);

        HotelDto response = new HotelDto(
            savedHotel.getId(),
            savedHotel.getName(),
            savedHotel.getDescription(),
            savedHotel.getAddress(),
            savedHotel.getPhone(),
            savedHotel.getPricePerNight(),
            savedHotel.getTotalRooms(),
            savedHotel.getAvailableRooms()
        );

        return ResponseEntity.ok(response);
    }

    // ✅ Get all hotels (DTO response)
    @GetMapping
    public ResponseEntity<List<HotelDto>> getAllHotels() {
        logger.info("Fetching all hotels");

        List<Hotel> hotels = hotelService.getAllHotels();

        List<HotelDto> response = hotels.stream()
            .map(h -> new HotelDto(
                h.getId(),
                h.getName(),
                h.getDescription(),
                h.getAddress(),
                h.getPhone(),
                h.getPricePerNight(),
                h.getTotalRooms(),
                h.getAvailableRooms()
            ))
            .collect(Collectors.toList());

        return ResponseEntity.ok(response);
    }

    // ✅ Get hotel by ID (DTO response)
    @GetMapping("/id/{id}")
    public ResponseEntity<HotelDto> getHotelById(@PathVariable Long id) {
        logger.info("Fetching hotel with ID: {}", id);
        Hotel hotel = hotelService.getHotelById(id);

        HotelDto response = new HotelDto(
            hotel.getId(),
            hotel.getName(),
            hotel.getDescription(),
            hotel.getAddress(),
            hotel.getPhone(),
            hotel.getPricePerNight(),
            hotel.getTotalRooms(),
            hotel.getAvailableRooms()
        );

        return ResponseEntity.ok(response);
    }

    // ✅ Get hotels by city (DTO response)
    @GetMapping("/{city}")
    public ResponseEntity<List<HotelDto>> getHotelsByCity(@PathVariable String city) {
        logger.info("Fetching hotels in city: {}", city);

        List<Hotel> hotels = hotelService.getHotelsByCity(city);

        List<HotelDto> response = hotels.stream()
            .map(h -> new HotelDto(
                h.getId(),
                h.getName(),
                h.getDescription(),
                h.getAddress(),
                h.getPhone(),
                h.getPricePerNight(),
                h.getTotalRooms(),
                h.getAvailableRooms()
            ))
            .collect(Collectors.toList());

        return ResponseEntity.ok(response);
    }

    
}