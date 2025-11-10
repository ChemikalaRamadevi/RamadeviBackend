package com.demo.Hotelbookingemanagement.dto;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class FacilityDtoTest {

    private FacilityDto facilityDto;

    @BeforeEach
    public void setUp() {
        facilityDto = new FacilityDto(1L, "WiFi", "High-speed wireless internet");
    }

    @Test
    public void testConstructorAndGetters() {
        assertThat(facilityDto.getId()).isEqualTo(1L);
        assertThat(facilityDto.getName()).isEqualTo("WiFi");
        assertThat(facilityDto.getDescription()).isEqualTo("High-speed wireless internet");
    }

    @Test
    public void testSetters() {
        facilityDto.setId(2L);
        facilityDto.setName("Pool");
        facilityDto.setDescription("Outdoor swimming pool");

        assertThat(facilityDto.getId()).isEqualTo(2L);
        assertThat(facilityDto.getName()).isEqualTo("Pool");
        assertThat(facilityDto.getDescription()).isEqualTo("Outdoor swimming pool");
    }

    @Test
    public void testDefaultConstructor() {
        FacilityDto emptyDto = new FacilityDto();
        assertThat(emptyDto).isNotNull();
    }
}