package com.demo.Hotelbookingemanagement.entities;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.HashSet;
import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class HotelTest {

    private Hotel hotel;
    private Location location;
    private User user;
    private Set<Facility> facilities;

    @BeforeEach
    public void setUp() {
        location = new Location();
        user = new User();
        facilities = new HashSet<>();
        facilities.add(new Facility()); // Assuming Facility has a default constructor

        hotel = new Hotel(
            1L,
            "Grand Palace",
            "Luxury hotel with sea view",
            "123 Beach Road",
            "9876543210",
            4500.0,
            100,
            80,
            location,
            user,
            facilities
        );
    }

    @Test
    public void testConstructorAndGetters() {
        assertThat(hotel.getId()).isEqualTo(1L);
        assertThat(hotel.getName()).isEqualTo("Grand Palace");
        assertThat(hotel.getDescription()).isEqualTo("Luxury hotel with sea view");
        assertThat(hotel.getAddress()).isEqualTo("123 Beach Road");
        assertThat(hotel.getPhone()).isEqualTo("9876543210");
        assertThat(hotel.getPricePerNight()).isEqualTo(4500.0);
        assertThat(hotel.getTotalRooms()).isEqualTo(100);
        assertThat(hotel.getAvailableRooms()).isEqualTo(80);
        assertThat(hotel.getLocation()).isEqualTo(location);
        assertThat(hotel.getUser()).isEqualTo(user);
        assertThat(hotel.getFacilities()).isEqualTo(facilities);
    }

    @Test
    public void testSetters() {
        Location newLocation = new Location();
        User newUser = new User();
        Set<Facility> newFacilities = new HashSet<>();
        newFacilities.add(new Facility());

        hotel.setName("Ocean View");
        hotel.setDescription("Updated description");
        hotel.setAddress("456 Lake Street");
        hotel.setPhone("1234567890");
        hotel.setPricePerNight(5000.0);
        hotel.setTotalRooms(120);
        hotel.setAvailableRooms(90);
        hotel.setLocation(newLocation);
        hotel.setUser(newUser);
        hotel.setFacilities(newFacilities);

        assertThat(hotel.getName()).isEqualTo("Ocean View");
        assertThat(hotel.getDescription()).isEqualTo("Updated description");
        assertThat(hotel.getAddress()).isEqualTo("456 Lake Street");
        assertThat(hotel.getPhone()).isEqualTo("1234567890");
        assertThat(hotel.getPricePerNight()).isEqualTo(5000.0);
        assertThat(hotel.getTotalRooms()).isEqualTo(120);
        assertThat(hotel.getAvailableRooms()).isEqualTo(90);
        assertThat(hotel.getLocation()).isEqualTo(newLocation);
        assertThat(hotel.getUser()).isEqualTo(newUser);
        assertThat(hotel.getFacilities()).isEqualTo(newFacilities);
    }

    @Test
    public void testDefaultConstructor() {
        Hotel emptyHotel = new Hotel();
        assertThat(emptyHotel).isNotNull();
    }
}