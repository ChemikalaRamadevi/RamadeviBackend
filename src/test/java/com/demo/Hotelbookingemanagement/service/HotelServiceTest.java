package com.demo.Hotelbookingemanagement.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

import java.util.*;

import com.demo.Hotelbookingemanagement.entities.*;
import com.demo.Hotelbookingemanagement.enums.Role;
import com.demo.Hotelbookingemanagement.exception.ResourceNotFoundException;
import com.demo.Hotelbookingemanagement.repository.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

public class HotelServiceTest {

    @Mock private LocationRepository locationRepository;
    @Mock private UserRepository userRepository;
    @Mock private FacilityRepository facilityRepository;
    @Mock private HotelRepository hotelRepository;

    @InjectMocks private HotelService hotelService;

    private Hotel hotel;
    private Location location;
    private User user;
    private Facility facility;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);

        location = new Location(1L, "Pune", "Maharashtra", "India", "411001", null);
        user = new User(1L, "Rama Devi", "rama@example.com", "pass", Role.ADMIN, 9876543210L);
        facility = new Facility(1L, "WiFi", "High-speed internet");

        hotel = new Hotel();
        hotel.setId(1L);
        hotel.setName("Test Hotel");
        hotel.setLocation(location);
        hotel.setUser(user);
        hotel.setFacilities(Set.of(facility));
    }

    @Test
    public void testAddHotel_Success() {
        when(locationRepository.findById(1L)).thenReturn(Optional.of(location));
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(facilityRepository.findById(1L)).thenReturn(Optional.of(facility));
        when(hotelRepository.save(any(Hotel.class))).thenReturn(hotel);

        Hotel savedHotel = hotelService.addHotel(hotel);

        assertThat(savedHotel).isNotNull();
        assertThat(savedHotel.getName()).isEqualTo("Test Hotel");
        verify(locationRepository).findById(1L);
        verify(userRepository).findById(1L);
        verify(facilityRepository).findById(1L);
        verify(hotelRepository).save(hotel);
    }

    @Test
    public void testAddHotel_LocationNotFound() {
        when(locationRepository.findById(1L)).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class, () -> hotelService.addHotel(hotel));
        assertThat(ex.getMessage()).isEqualTo("Location not found");
    }

    @Test
    public void testAddHotel_UserNotFound() {
        when(locationRepository.findById(1L)).thenReturn(Optional.of(location));
        when(userRepository.findById(1L)).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class, () -> hotelService.addHotel(hotel));
        assertThat(ex.getMessage()).isEqualTo("User not found");
    }

    @Test
    public void testAddHotel_FacilityNotFound() {
        when(locationRepository.findById(1L)).thenReturn(Optional.of(location));
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(facilityRepository.findById(1L)).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class, () -> hotelService.addHotel(hotel));
        assertThat(ex.getMessage()).isEqualTo("Facility not found with id: 1");
    }

    @Test
    public void testGetHotelsByCity() {
        when(hotelRepository.findByLocationCityContainingIgnoreCase("Pune")).thenReturn(List.of(hotel));
        List<Hotel> hotels = hotelService.getHotelsByCity("Pune");
        assertThat(hotels).containsExactly(hotel);
    }

    @Test
    public void testGetHotelById_Success() {
        when(hotelRepository.findById(1L)).thenReturn(Optional.of(hotel));
        Hotel found = hotelService.getHotelById(1L);
        assertThat(found).isEqualTo(hotel);
    }

    @Test
    public void testGetHotelById_NotFound() {
        when(hotelRepository.findById(99L)).thenReturn(Optional.empty());

        ResourceNotFoundException ex = assertThrows(ResourceNotFoundException.class, () -> {
            hotelService.getHotelById(99L);
        });

        assertThat(ex.getMessage()).isEqualTo("Hotel not found");
    }

    @Test
    public void testGetAllHotels() {
        when(hotelRepository.findAll()).thenReturn(List.of(hotel));
        List<Hotel> hotels = hotelService.getAllHotels();
        assertThat(hotels).containsExactly(hotel);
    }
}