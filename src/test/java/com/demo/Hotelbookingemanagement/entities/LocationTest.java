package com.demo.Hotelbookingemanagement.entities;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class LocationTest {

    private Location location;
    private List<Hotel> hotels;

    @BeforeEach
    public void setUp() {
        hotels = new ArrayList<>();
        hotels.add(new Hotel()); // Assuming Hotel has a default constructor

        location = new Location(
            1L,
            "Pune",
            "Maharashtra",
            "India",
            "411001",
            hotels
        );
    }

    @Test
    public void testConstructorAndGetters() {
        assertThat(location.getId()).isEqualTo(1L);
        assertThat(location.getCity()).isEqualTo("Pune");
        assertThat(location.getState()).isEqualTo("Maharashtra");
        assertThat(location.getCountry()).isEqualTo("India");
        assertThat(location.getZipCode()).isEqualTo("411001");
        assertThat(location.getHotels()).isEqualTo(hotels);
    }

    @Test
    public void testSetters() {
        List<Hotel> newHotels = new ArrayList<>();
        newHotels.add(new Hotel());

        location.setCity("Mumbai");
        location.setState("Maharashtra");
        location.setCountry("India");
        location.setZipCode("400001");
        location.setHotels(newHotels);

        assertThat(location.getCity()).isEqualTo("Mumbai");
        assertThat(location.getState()).isEqualTo("Maharashtra");
        assertThat(location.getCountry()).isEqualTo("India");
        assertThat(location.getZipCode()).isEqualTo("400001");
        assertThat(location.getHotels()).isEqualTo(newHotels);
    }

    @Test
    public void testDefaultConstructor() {
        Location emptyLocation = new Location();
        assertThat(emptyLocation).isNotNull();
    }
}