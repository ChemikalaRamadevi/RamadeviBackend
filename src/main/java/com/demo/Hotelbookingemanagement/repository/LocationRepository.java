package com.demo.Hotelbookingemanagement.repository;
 

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.demo.Hotelbookingemanagement.entities.Location;
@Repository
public interface LocationRepository extends JpaRepository<Location, Long> {}
 