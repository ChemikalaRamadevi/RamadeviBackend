package com.demo.Hotelbookingemanagement.repository;
 

import java.util.List;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.demo.Hotelbookingemanagement.entities.Hotel;
@Repository 
public interface HotelRepository extends JpaRepository<Hotel, Long> {
    List<Hotel> findByLocationCityContainingIgnoreCase(String city);
}
 