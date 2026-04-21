package com.urbanglide;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * UrbanGlide Ride-Sharing System - Main Application
 * 
 * Design Patterns Applied:
 * - Singleton Pattern: Spring Boot manages beans as singletons by default
 * - GRASP Controller: REST Controllers handle incoming requests
 */
@SpringBootApplication
public class UrbanGlideApplication {

    public static void main(String[] args) {
        SpringApplication.run(UrbanGlideApplication.class, args);
    }
}
