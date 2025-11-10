package com.demo.Hotelbookingemanagement.repository;
 

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.demo.Hotelbookingemanagement.entities.User;
 @Repository
public interface UserRepository extends JpaRepository<User, Long> {
    //Optional<User> findByEmail(String email);
	 User findByEmail(String email);
    boolean existsByEmail(String email);
}
 