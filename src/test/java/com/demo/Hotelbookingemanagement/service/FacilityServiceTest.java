package com.demo.Hotelbookingemanagement.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import com.demo.Hotelbookingemanagement.entities.Facility;
import com.demo.Hotelbookingemanagement.repository.FacilityRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

public class FacilityServiceTest {

    @Mock
    private FacilityRepository facilityRepository;

    @InjectMocks
    private FacilityService facilityService;

    private Facility facility;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        facility = new Facility(1L, "WiFi", "High-speed internet");
    }

    @Test
    public void testAddFacility_Success() {
        when(facilityRepository.existsByName("WiFi")).thenReturn(false);
        when(facilityRepository.save(facility)).thenReturn(facility);

        Facility saved = facilityService.addFacility(facility);
        assertThat(saved).isEqualTo(facility);
        verify(facilityRepository).save(facility);
    }

    @Test
    public void testAddFacility_DuplicateName() {
        when(facilityRepository.existsByName("WiFi")).thenReturn(true);

        RuntimeException ex = assertThrows(RuntimeException.class, () -> {
            facilityService.addFacility(facility);
        });

        assertThat(ex.getMessage()).isEqualTo("Facility already exists with name: WiFi");
    }

    @Test
    public void testUpdateFacility_Success() {
        Facility updated = new Facility(1L, "Pool", "Outdoor pool");
        when(facilityRepository.findById(1L)).thenReturn(Optional.of(facility));
        when(facilityRepository.save(any(Facility.class))).thenReturn(updated);

        Facility result = facilityService.updateFacility(1L, updated);
        assertThat(result.getName()).isEqualTo("Pool");
        assertThat(result.getDescription()).isEqualTo("Outdoor pool");
    }

    @Test
    public void testUpdateFacility_NotFound() {
        when(facilityRepository.findById(99L)).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class, () -> {
            facilityService.updateFacility(99L, facility);
        });

        assertThat(ex.getMessage()).isEqualTo("Facility not found with id: 99");
    }

    @Test
    public void testDeleteFacility_Success() {
        when(facilityRepository.existsById(1L)).thenReturn(true);
        doNothing().when(facilityRepository).deleteById(1L);

        facilityService.deleteFacility(1L);
        verify(facilityRepository).deleteById(1L);
    }

    @Test
    public void testDeleteFacility_NotFound() {
        when(facilityRepository.existsById(99L)).thenReturn(false);

        RuntimeException ex = assertThrows(RuntimeException.class, () -> {
            facilityService.deleteFacility(99L);
        });

        assertThat(ex.getMessage()).isEqualTo("Facility not found with id: 99");
    }

    @Test
    public void testGetFacilityById_Success() {
        when(facilityRepository.findById(1L)).thenReturn(Optional.of(facility));
        Facility found = facilityService.getFacilityById(1L);
        assertThat(found).isEqualTo(facility);
    }

    @Test
    public void testGetFacilityById_NotFound() {
        when(facilityRepository.findById(99L)).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class, () -> {
            facilityService.getFacilityById(99L);
        });

        assertThat(ex.getMessage()).isEqualTo("Facility not found with id: 99");
    }

    @Test
    public void testGetAllFacilities() {
        when(facilityRepository.findAll()).thenReturn(Arrays.asList(facility));
        List<Facility> facilities = facilityService.getAllFacilities();
        assertThat(facilities).containsExactly(facility);
    }
}