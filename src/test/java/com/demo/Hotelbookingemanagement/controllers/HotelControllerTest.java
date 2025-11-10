package com.demo.Hotelbookingemanagement.controllers;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import com.demo.Hotelbookingemanagement.controller.HotelController;
import com.demo.Hotelbookingemanagement.dto.HotelDto;
import com.demo.Hotelbookingemanagement.entities.Hotel;
import com.demo.Hotelbookingemanagement.service.HotelService;
public class HotelControllerTest {
    @Mock
    private HotelService hotelService;
    @InjectMocks
    private HotelController hotelController;
    private Hotel hotel;
    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        hotel = new Hotel();
        hotel.setId(1L);
        hotel.setName("Sai Residency");
        hotel.setDescription("Comfortable stay");
        hotel.setAddress("Pune, Maharashtra");
        hotel.setPhone("9876543210");
        hotel.setPricePerNight(1500.00);
        hotel.setTotalRooms(50);
        hotel.setAvailableRooms(20);
    }
    @Test
    void testAddHotel() {
        when(hotelService.addHotel(any(Hotel.class))).thenReturn(hotel);
        ResponseEntity<HotelDto> response = hotelController.addHotel(hotel);
        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
        HotelDto dto = response.getBody();
        assertNotNull(dto);
        assertEquals(hotel.getId(), dto.getId());
        assertEquals(hotel.getName(), dto.getName());
        assertEquals(hotel.getDescription(), dto.getDescription());
        assertEquals(hotel.getAddress(), dto.getAddress());
        assertEquals(hotel.getPhone(), dto.getPhone());
        assertEquals(hotel.getPricePerNight(), dto.getPricePerNight());
        assertEquals(hotel.getTotalRooms(), dto.getTotalRooms());
        assertEquals(hotel.getAvailableRooms(), dto.getAvailableRooms());
        verify(hotelService, times(1)).addHotel(hotel);
    }
    @Test
    void testGetAllHotels() {
        when(hotelService.getAllHotels()).thenReturn(Arrays.asList(hotel));
        ResponseEntity<List<HotelDto>> response = hotelController.getAllHotels();
        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
        assertEquals(1, response.getBody().size());
        HotelDto dto = response.getBody().get(0);
        assertEquals(hotel.getId(), dto.getId());
        assertEquals(hotel.getName(), dto.getName());
        assertEquals(hotel.getDescription(), dto.getDescription());
        assertEquals(hotel.getAddress(), dto.getAddress());
        assertEquals(hotel.getPhone(), dto.getPhone());
        assertEquals(hotel.getPricePerNight(), dto.getPricePerNight());
        assertEquals(hotel.getTotalRooms(), dto.getTotalRooms());
        assertEquals(hotel.getAvailableRooms(), dto.getAvailableRooms());
        verify(hotelService, times(1)).getAllHotels();
    }
    @Test
    void testGetHotelById() {
        when(hotelService.getHotelById(1L)).thenReturn(hotel);
        ResponseEntity<HotelDto> response = hotelController.getHotelById(1L);
        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
        HotelDto dto = response.getBody();
        assertEquals(hotel.getId(), dto.getId());
        assertEquals(hotel.getName(), dto.getName());
        assertEquals(hotel.getDescription(), dto.getDescription());
        assertEquals(hotel.getAddress(), dto.getAddress());
        assertEquals(hotel.getPhone(), dto.getPhone());
        assertEquals(hotel.getPricePerNight(), dto.getPricePerNight());
        assertEquals(hotel.getTotalRooms(), dto.getTotalRooms());
        assertEquals(hotel.getAvailableRooms(), dto.getAvailableRooms());
        verify(hotelService, times(1)).getHotelById(1L);
    }
    @Test
    void testGetHotelsByCity() {
        when(hotelService.getHotelsByCity("Pune")).thenReturn(Arrays.asList(hotel));
        ResponseEntity<List<HotelDto>> response = hotelController.getHotelsByCity("Pune");
        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
        assertEquals(1, response.getBody().size());
        HotelDto dto = response.getBody().get(0);
        assertEquals(hotel.getId(), dto.getId());
        assertEquals(hotel.getName(), dto.getName());
        assertEquals(hotel.getDescription(), dto.getDescription());
        assertEquals(hotel.getAddress(), dto.getAddress());
        assertEquals(hotel.getPhone(), dto.getPhone());
        assertEquals(hotel.getPricePerNight(), dto.getPricePerNight());
        assertEquals(hotel.getTotalRooms(), dto.getTotalRooms());
        assertEquals(hotel.getAvailableRooms(), dto.getAvailableRooms());
        verify(hotelService, times(1)).getHotelsByCity("Pune");
    }
}
 