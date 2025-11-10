package com.demo.Hotelbookingemanagement.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.Hotelbookingemanagement.dto.FacilityDto;
import com.demo.Hotelbookingemanagement.entities.Facility;
import com.demo.Hotelbookingemanagement.service.FacilityService;

@RestController
@RequestMapping("/api/facilities")
//@CrossOrigin(origins = "*")
public class FacilityController {
	 private static final Logger logger = LogManager.getLogger(FacilityController.class);

    @Autowired
    private FacilityService facilityService;

    // ✅ Add new facility
    @PostMapping
    public Facility addFacility(@RequestBody Facility facility) {
        return facilityService.addFacility(facility);
    }

    // ✅ Update facility
    @PutMapping("/{id}")
    public Facility updateFacility(@PathVariable Long id, @RequestBody Facility facility) {
        return facilityService.updateFacility(id, facility);
    }

    // ✅ Delete facility
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteFacility(@PathVariable Long id) {
        logger.info("Deleting facility with ID: {}", id);
        facilityService.deleteFacility(id);
        return ResponseEntity.ok("Facility deleted successfully");
    }

    // ✅ Get facility by ID
    @GetMapping("/{id}")
    public ResponseEntity<FacilityDto> getFacilityById(@PathVariable Long id) {
        logger.info("Fetching facility with ID: {}", id);
        Facility facility = facilityService.getFacilityById(id);

        FacilityDto response = new FacilityDto(
            facility.getId(),
            facility.getName(),
            facility.getDescription()
        );

        return ResponseEntity.ok(response);
    }

    // ✅ Get all facilities
    @GetMapping
    public ResponseEntity<List<FacilityDto>> getAllFacilities() {
        logger.info("Fetching all facilities");

        List<Facility> facilities = facilityService.getAllFacilities();

        List<FacilityDto> response = facilities.stream()
            .map(facility -> new FacilityDto(
                facility.getId(),
                facility.getName(),
                facility.getDescription()
            ))
            .collect(Collectors.toList());

        return ResponseEntity.ok(response);
    }
}