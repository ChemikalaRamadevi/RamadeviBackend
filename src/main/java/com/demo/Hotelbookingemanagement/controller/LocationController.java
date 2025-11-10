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
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.Hotelbookingemanagement.dto.LocationDto;
import com.demo.Hotelbookingemanagement.entities.Location;
import com.demo.Hotelbookingemanagement.service.LocationService;

@RestController
@RequestMapping("/api/locations")
//@CrossOrigin(origins = "*")
public class LocationController {

    private static final Logger logger = LogManager.getLogger(LocationController.class);

    @Autowired
    private LocationService locationService;

    // ✅ Add a new location using DTO directly
    @PostMapping
    public ResponseEntity<Location> saveLocation(@RequestBody LocationDto locationDTO) {
        logger.info("Saving location: {}, {}, {}", locationDTO.getCity(), locationDTO.getState(), locationDTO.getCountry());

        Location location = new Location();
        location.setCity(locationDTO.getCity());
        location.setState(locationDTO.getState());
        location.setCountry(locationDTO.getCountry());
        location.setZipCode(locationDTO.getZipCode());

        Location savedLocation = locationService.saveLocation(location);
        return ResponseEntity.ok(savedLocation);
    }

    
    
    @GetMapping
    public ResponseEntity<List<LocationDto>> getAllLocations() {
        logger.info("Fetching all locations");

        List<Location> locations = locationService.getAllLocations();

        List<LocationDto> response = locations.stream()
            .map(loc -> new LocationDto(
                loc.getId(),
                loc.getCity(),
                loc.getState(),
                loc.getCountry(),
                loc.getZipCode()
            ))
            .collect(Collectors.toList());

        return ResponseEntity.ok(response);
    }

    // ✅ Get location by ID

@GetMapping("/{id}")
public ResponseEntity<LocationDto> getLocationById(@PathVariable Long id) {
    logger.info("Fetching location with ID: {}", id);
    Location location = locationService.getLocationById(id);

    LocationDto response = new LocationDto(
        location.getId(),
        location.getCity(),
        location.getState(),
        location.getCountry(),
        location.getZipCode()
    );

    return ResponseEntity.ok(response);
}

}