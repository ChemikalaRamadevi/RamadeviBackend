package com.demo.Hotelbookingemanagement.repository;
 

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.demo.Hotelbookingemanagement.entities.Facility;
@Repository
public interface FacilityRepository extends JpaRepository<Facility, Long> {
	boolean existsByName(String name);
}
 