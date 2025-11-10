package com.demo.Hotelbookingemanagement.controllers;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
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

import com.demo.Hotelbookingemanagement.controller.FacilityController;
import com.demo.Hotelbookingemanagement.dto.FacilityDto;
import com.demo.Hotelbookingemanagement.entities.Facility;
import com.demo.Hotelbookingemanagement.service.FacilityService;
public class FacilityControllerTest {
    @Mock
    private FacilityService facilityService;
    @InjectMocks
    private FacilityController facilityController;
    private Facility facility;
    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        facility = new Facility();
        facility.setId(1L);
        facility.setName("WiFi");
        facility.setDescription("High-speed internet");
    }
    @Test
    void testAddFacility() {
        when(facilityService.addFacility(any(Facility.class))).thenReturn(facility);
        Facility result = facilityController.addFacility(facility);
        assertNotNull(result);
        assertEquals(facility.getId(), result.getId());
        assertEquals(facility.getName(), result.getName());
        assertEquals(facility.getDescription(), result.getDescription());
        verify(facilityService, times(1)).addFacility(facility);
    }
    @Test
    void testUpdateFacility() {
        when(facilityService.updateFacility(eq(1L), any(Facility.class))).thenReturn(facility);
        Facility result = facilityController.updateFacility(1L, facility);
        assertNotNull(result);
        assertEquals(facility.getId(), result.getId());
        assertEquals(facility.getName(), result.getName());
        assertEquals(facility.getDescription(), result.getDescription());
        verify(facilityService, times(1)).updateFacility(1L, facility);
    }
    @Test
    void testDeleteFacility() {
        doNothing().when(facilityService).deleteFacility(1L);
        ResponseEntity<String> response = facilityController.deleteFacility(1L);
        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
        assertEquals("Facility deleted successfully", response.getBody());
        verify(facilityService, times(1)).deleteFacility(1L);
    }
    @Test
    void testGetFacilityById() {
        when(facilityService.getFacilityById(1L)).thenReturn(facility);
        ResponseEntity<FacilityDto> response = facilityController.getFacilityById(1L);
        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
        FacilityDto dto = response.getBody();
        assertEquals(facility.getId(), dto.getId());
        assertEquals(facility.getName(), dto.getName());
        assertEquals(facility.getDescription(), dto.getDescription());
        verify(facilityService, times(1)).getFacilityById(1L);
    }
    @Test
    void testGetAllFacilities() {
        when(facilityService.getAllFacilities()).thenReturn(Arrays.asList(facility));
        ResponseEntity<List<FacilityDto>> response = facilityController.getAllFacilities();
        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
        assertEquals(1, response.getBody().size());
        FacilityDto dto = response.getBody().get(0);
        assertEquals(facility.getId(), dto.getId());
        assertEquals(facility.getName(), dto.getName());
        assertEquals(facility.getDescription(), dto.getDescription());
        verify(facilityService, times(1)).getAllFacilities();
    }
}
 