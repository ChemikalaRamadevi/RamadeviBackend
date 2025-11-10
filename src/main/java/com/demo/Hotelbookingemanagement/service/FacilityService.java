package com.demo.Hotelbookingemanagement.service;
 
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.Hotelbookingemanagement.entities.Facility;
import com.demo.Hotelbookingemanagement.repository.FacilityRepository;
 
@Service
public class FacilityService {
 
    @Autowired
    private FacilityRepository facilityRepository;
 
    // ✅ Add new facility
    public Facility addFacility(Facility facility) {
        if (facilityRepository.existsByName(facility.getName())) {
            throw new RuntimeException("Facility already exists with name: " + facility.getName());
        }
        return facilityRepository.save(facility);
    }
 
    // ✅ Update facility
    public Facility updateFacility(Long id, Facility updatedFacility) {
        Facility facility = facilityRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Facility not found with id: " + id));
 
        facility.setName(updatedFacility.getName());
        facility.setDescription(updatedFacility.getDescription());
 
        return facilityRepository.save(facility);
    }
 
    // ✅ Delete facility
    public void deleteFacility(Long id) {
        if (!facilityRepository.existsById(id)) {
            throw new RuntimeException("Facility not found with id: " + id);
        }
        facilityRepository.deleteById(id);
    }
 
    // ✅ Get facility by ID
    public Facility getFacilityById(Long id) {
        return facilityRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Facility not found with id: " + id));
    }
 
    // ✅ Get all facilities
    public List<Facility> getAllFacilities() {
        return facilityRepository.findAll();
    }
}
 