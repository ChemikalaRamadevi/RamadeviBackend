package com.demo.Hotelbookingemanagement.service;
 

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.Hotelbookingemanagement.entities.Location;
import com.demo.Hotelbookingemanagement.exception.ResourceNotFoundException;
import com.demo.Hotelbookingemanagement.repository.LocationRepository;
 
@Service
public class LocationService {
 
    @Autowired
    private LocationRepository locationRepository;
 
    public Location saveLocation(Location location) {
        return locationRepository.save(location);
    }
 
    public List<Location> getAllLocations() {
        return locationRepository.findAll();
    }
 
    public Location getLocationById(Long id) {
        return locationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Location not found"));
    }
}
 