package com.demo.Hotelbookingemanagement.controllers;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import com.demo.Hotelbookingemanagement.controller.LocationController;
import com.demo.Hotelbookingemanagement.dto.LocationDto;
import com.demo.Hotelbookingemanagement.entities.Location;
import com.demo.Hotelbookingemanagement.service.LocationService;
public class LocationControllerTest {
    @Mock
    private LocationService locationService;
    @InjectMocks
    private LocationController locationController;
    private Location location;
    private LocationDto locationDto;
    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        location = new Location();
        location.setId(1L);
        location.setCity("Pune");
        location.setState("Maharashtra");
        location.setCountry("India");
        location.setZipCode("411001");
        locationDto = new LocationDto();
        locationDto.setCity("Pune");
        locationDto.setState("Maharashtra");
        locationDto.setCountry("India");
        locationDto.setZipCode("411001");
    }
    @Test
    void testSaveLocation() {
        when(locationService.saveLocation(any(Location.class))).thenReturn(location);
        ResponseEntity<Location> response = locationController.saveLocation(locationDto);
        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
        assertEquals(location, response.getBody());
        verify(locationService, times(1)).saveLocation(any(Location.class));
    }
    @Test
    void testGetAllLocations() {
        when(locationService.getAllLocations()).thenReturn(Arrays.asList(location));
        ResponseEntity<List<LocationDto>> response = locationController.getAllLocations();
        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
        assertEquals(1, response.getBody().size());
        LocationDto dto = response.getBody().get(0);
        assertEquals(location.getId(), dto.getId());
        assertEquals(location.getCity(), dto.getCity());
        assertEquals(location.getState(), dto.getState());
        assertEquals(location.getCountry(), dto.getCountry());
        assertEquals(location.getZipCode(), dto.getZipCode());
        verify(locationService, times(1)).getAllLocations();
    }
    @Test
    void testGetLocationById() {
        when(locationService.getLocationById(1L)).thenReturn(location);
        ResponseEntity<LocationDto> response = locationController.getLocationById(1L);
        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
        LocationDto dto = response.getBody();
        assertEquals(location.getId(), dto.getId());
        assertEquals(location.getCity(), dto.getCity());
        assertEquals(location.getState(), dto.getState());
        assertEquals(location.getCountry(), dto.getCountry());
        assertEquals(location.getZipCode(), dto.getZipCode());
        verify(locationService, times(1)).getLocationById(1L);
    }
}
 