package com.demo.Hotelbookingemanagement.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.demo.Hotelbookingemanagement.entities.Booking;
import com.demo.Hotelbookingemanagement.entities.User;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByUser(User user); // or findByUserId(Long userId)
    List<Booking> findByHotelId(Long hotelId);
}
