package com.demo.Hotelbookingemanagement.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import com.demo.Hotelbookingemanagement.entities.Location;
import com.demo.Hotelbookingemanagement.exception.ResourceNotFoundException;
import com.demo.Hotelbookingemanagement.repository.LocationRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

public class LocationServiceTest {

    @Mock
    private LocationRepository locationRepository;

    @InjectMocks
    private LocationService locationService;

    private Location location;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        location = new Location(1L, "Pune", "Maharashtra", "India", "411001", null);
    }

    @Test
    public void testSaveLocation() {
        when(locationRepository.save(location)).thenReturn(location);
        Location saved = locationService.saveLocation(location);
        assertThat(saved).isEqualTo(location);
        verify(locationRepository).save(location);
    }

    @Test
    public void testGetAllLocations() {
        when(locationRepository.findAll()).thenReturn(Arrays.asList(location));
        List<Location> locations = locationService.getAllLocations();
        assertThat(locations).containsExactly(location);
        verify(locationRepository).findAll();
    }

    @Test
    public void testGetLocationById_Success() {
        when(locationRepository.findById(1L)).thenReturn(Optional.of(location));
        Location found = locationService.getLocationById(1L);
        assertThat(found).isEqualTo(location);
        verify(locationRepository).findById(1L);
    }

    @Test
    public void testGetLocationById_NotFound() {
        when(locationRepository.findById(99L)).thenReturn(Optional.empty());

        ResourceNotFoundException exception = assertThrows(ResourceNotFoundException.class, () -> {
            locationService.getLocationById(99L);
        });

        assertThat(exception.getMessage()).isEqualTo("Location not found");
        verify(locationRepository).findById(99L);
    }
}