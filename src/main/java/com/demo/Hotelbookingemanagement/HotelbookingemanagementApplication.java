package com.demo.Hotelbookingemanagement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
//@EnableJpaRepositories(basePackages = "com.demo.Hotelbookingemanagement.repository")
//@EntityScan(basePackages = "com.demo.Hotelbookingemanagement.entities")
//@ComponentScan(basePackages = "com.demo.Hotelbookingemanagement")
public class HotelbookingemanagementApplication {

    public static void main(String[] args) {
        SpringApplication.run(HotelbookingemanagementApplication.class, args);
    }
}