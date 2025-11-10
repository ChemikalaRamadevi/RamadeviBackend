package com.demo.Hotelbookingemanagement.entities;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.HashSet;
import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class FacilityTest {

    private Facility facility;
    private Set<Hotel> hotels;

    @BeforeEach
    public void setUp() {
        hotels = new HashSet<>();
        hotels.add(new Hotel()); // Assuming Hotel has a default constructor

        facility = new Facility(1L, "WiFi", "High-speed wireless internet");
        facility.setHotels(hotels);
    }

    @Test
    public void testConstructorAndGetters() {
        assertThat(facility.getId()).isEqualTo(1L);
        assertThat(facility.getName()).isEqualTo("WiFi");
        assertThat(facility.getDescription()).isEqualTo("High-speed wireless internet");
        assertThat(facility.getHotels()).isEqualTo(hotels);
    }

    @Test
    public void testSetters() {
        Set<Hotel> newHotels = new HashSet<>();
        newHotels.add(new Hotel());

        facility.setId(2L);
        facility.setName("Pool");
        facility.setDescription("Outdoor swimming pool");
        facility.setHotels(newHotels);

        assertThat(facility.getId()).isEqualTo(2L);
        assertThat(facility.getName()).isEqualTo("Pool");
        assertThat(facility.getDescription()).isEqualTo("Outdoor swimming pool");
        assertThat(facility.getHotels()).isEqualTo(newHotels);
    }

    @Test
    public void testDefaultConstructor() {
        Facility emptyFacility = new Facility();
        assertThat(emptyFacility).isNotNull();
    }
}