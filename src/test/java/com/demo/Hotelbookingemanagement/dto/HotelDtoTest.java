package com.demo.Hotelbookingemanagement.dto;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class HotelDtoTest {

    private HotelDto hotelDto;

    @BeforeEach
    public void setUp() {
        hotelDto = new HotelDto(
            1L,
            "Grand Palace",
            "Luxury hotel with sea view",
            "123 Beach Road",
            "9876543210",
            4500.0,
            100,
            80
        );
    }

    @Test
    public void testConstructorAndGetters() {
        assertThat(hotelDto.getId()).isEqualTo(1L);
        assertThat(hotelDto.getName()).isEqualTo("Grand Palace");
        assertThat(hotelDto.getDescription()).isEqualTo("Luxury hotel with sea view");
        assertThat(hotelDto.getAddress()).isEqualTo("123 Beach Road");
        assertThat(hotelDto.getPhone()).isEqualTo("9876543210");
        assertThat(hotelDto.getPricePerNight()).isEqualTo(4500.0);
        assertThat(hotelDto.getTotalRooms()).isEqualTo(100);
        assertThat(hotelDto.getAvailableRooms()).isEqualTo(80);
    }

    @Test
    public void testSetters() {
        hotelDto.setId(2L);
        hotelDto.setName("Ocean View");
        hotelDto.setDescription("Updated description");
        hotelDto.setAddress("456 Lake Street");
        hotelDto.setPhone("1234567890");
        hotelDto.setPricePerNight(5000.0);
        hotelDto.setTotalRooms(120);
        hotelDto.setAvailableRooms(90);

        assertThat(hotelDto.getId()).isEqualTo(2L);
        assertThat(hotelDto.getName()).isEqualTo("Ocean View");
        assertThat(hotelDto.getDescription()).isEqualTo("Updated description");
        assertThat(hotelDto.getAddress()).isEqualTo("456 Lake Street");
        assertThat(hotelDto.getPhone()).isEqualTo("1234567890");
        assertThat(hotelDto.getPricePerNight()).isEqualTo(5000.0);
        assertThat(hotelDto.getTotalRooms()).isEqualTo(120);
        assertThat(hotelDto.getAvailableRooms()).isEqualTo(90);
    }

    @Test
    public void testDefaultConstructor() {
        HotelDto emptyDto = new HotelDto();
        assertThat(emptyDto).isNotNull();
    }
}