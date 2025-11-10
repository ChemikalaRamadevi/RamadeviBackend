package com.demo.Hotelbookingemanagement.dto;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class LocationDtoTest {

    private LocationDto locationDto;

    @BeforeEach
    public void setUp() {
        locationDto = new LocationDto(1L, "Pune", "Maharashtra", "India", "411001");
    }

    @Test
    public void testConstructorAndGetters() {
        assertThat(locationDto.getId()).isEqualTo(1L);
        assertThat(locationDto.getCity()).isEqualTo("Pune");
        assertThat(locationDto.getState()).isEqualTo("Maharashtra");
        assertThat(locationDto.getCountry()).isEqualTo("India");
        assertThat(locationDto.getZipCode()).isEqualTo("411001");
    }

    @Test
    public void testSetters() {
        locationDto.setId(2L);
        locationDto.setCity("Mumbai");
        locationDto.setState("Maharashtra");
        locationDto.setCountry("India");
        locationDto.setZipCode("400001");

        assertThat(locationDto.getId()).isEqualTo(2L);
        assertThat(locationDto.getCity()).isEqualTo("Mumbai");
        assertThat(locationDto.getState()).isEqualTo("Maharashtra");
        assertThat(locationDto.getCountry()).isEqualTo("India");
        assertThat(locationDto.getZipCode()).isEqualTo("400001");
    }

    @Test
    public void testDefaultConstructor() {
        LocationDto emptyDto = new LocationDto();
        assertThat(emptyDto).isNotNull();
    }
}