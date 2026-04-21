package com.urbanglide.controller;

import com.urbanglide.dto.DriverRegistrationDTO;
import com.urbanglide.dto.LoginDTO;
import com.urbanglide.model.Driver;
import com.urbanglide.service.DriverService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * DriverController - REST Controller for Driver operations
 * 
 * GRASP: Controller - Handles incoming system events for Driver domain
 * SOLID: Single Responsibility - Only handles Driver-related HTTP endpoints
 */
@RestController
@RequestMapping("/api/drivers")
public class DriverController {

    private final DriverService driverService;

    @Autowired
    public DriverController(DriverService driverService) {
        this.driverService = driverService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody DriverRegistrationDTO dto) {
        try {
            Driver driver = driverService.registerDriver(dto);
            Map<String, Object> response = new HashMap<>();
            response.put("id", driver.getId());
            response.put("name", driver.getName());
            response.put("email", driver.getEmail());
            response.put("phoneNumber", driver.getPhoneNumber());
            response.put("rating", driver.getRating());
            response.put("licenseNumber", driver.getLicenseNumber());
            response.put("isAvailable", driver.getIsAvailable());
            response.put("role", "DRIVER");
            if (driver.getVehicle() != null) {
                response.put("vehicleDetails", driver.getVehicle().getDetails());
                response.put("vehiclePlateNumber", driver.getVehicle().getPlateNumber());
                response.put("vehicleModel", driver.getVehicle().getModel());
            }
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginDTO dto) {
        try {
            Driver driver = driverService.loginDriver(dto.getEmail(), dto.getPassword());
            Map<String, Object> response = new HashMap<>();
            response.put("id", driver.getId());
            response.put("name", driver.getName());
            response.put("email", driver.getEmail());
            response.put("phoneNumber", driver.getPhoneNumber());
            response.put("rating", driver.getRating());
            response.put("licenseNumber", driver.getLicenseNumber());
            response.put("isAvailable", driver.getIsAvailable());
            response.put("role", "DRIVER");
            if (driver.getVehicle() != null) {
                response.put("vehicleDetails", driver.getVehicle().getDetails());
                response.put("vehiclePlateNumber", driver.getVehicle().getPlateNumber());
                response.put("vehicleModel", driver.getVehicle().getModel());
            }
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping
    public ResponseEntity<?> getAllDrivers() {
        List<Driver> drivers = driverService.getAllDrivers();
        return ResponseEntity.ok(drivers.stream().map(d -> {
            Map<String, Object> map = new HashMap<>();
            map.put("id", d.getId());
            map.put("name", d.getName());
            map.put("email", d.getEmail());
            map.put("phoneNumber", d.getPhoneNumber());
            map.put("rating", d.getRating());
            map.put("isAvailable", d.getIsAvailable());
            map.put("licenseNumber", d.getLicenseNumber());
            if (d.getVehicle() != null) {
                map.put("vehicleDetails", d.getVehicle().getDetails());
            }
            return map;
        }).toList());
    }

    @GetMapping("/available")
    public ResponseEntity<?> getAvailableDrivers() {
        List<Driver> drivers = driverService.findNearbyDrivers();
        return ResponseEntity.ok(drivers.stream().map(d -> {
            Map<String, Object> map = new HashMap<>();
            map.put("id", d.getId());
            map.put("name", d.getName());
            map.put("rating", d.getRating());
            map.put("isAvailable", d.getIsAvailable());
            if (d.getVehicle() != null) {
                map.put("vehicleDetails", d.getVehicle().getDetails());
            }
            return map;
        }).toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getDriver(@PathVariable String id) {
        try {
            Driver driver = driverService.getDriverById(id);
            Map<String, Object> response = new HashMap<>();
            response.put("id", driver.getId());
            response.put("name", driver.getName());
            response.put("email", driver.getEmail());
            response.put("phoneNumber", driver.getPhoneNumber());
            response.put("rating", driver.getRating());
            response.put("licenseNumber", driver.getLicenseNumber());
            response.put("isAvailable", driver.getIsAvailable());
            response.put("role", "DRIVER");
            if (driver.getVehicle() != null) {
                response.put("vehicleDetails", driver.getVehicle().getDetails());
            }
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PatchMapping("/{id}/availability")
    public ResponseEntity<?> updateAvailability(@PathVariable String id, @RequestBody Map<String, Boolean> body) {
        try {
            Driver driver = driverService.updateAvailability(id, body.get("isAvailable"));
            return ResponseEntity.ok(Map.of("id", driver.getId(), "isAvailable", driver.getIsAvailable()));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PatchMapping("/{id}/location")
    public ResponseEntity<?> updateLocation(@PathVariable String id, @RequestBody Map<String, Double> body) {
        try {
            Driver driver = driverService.updateLocation(id, body.get("latitude"), body.get("longitude"));
            return ResponseEntity.ok(Map.of("id", driver.getId(), "latitude", driver.getCurrentLatitude(), "longitude", driver.getCurrentLongitude()));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
}
