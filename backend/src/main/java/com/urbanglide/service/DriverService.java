package com.urbanglide.service;

import com.urbanglide.dto.DriverRegistrationDTO;
import com.urbanglide.model.Driver;
import com.urbanglide.model.Vehicle;
import com.urbanglide.repository.DriverRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.logging.Logger;

/**
 * DriverService - Handles driver-related business logic
 * 
 * SOLID: Single Responsibility - Only handles Driver domain operations
 * GRASP: High Cohesion - All methods relate to Driver management
 * Singleton Pattern: Spring manages as singleton bean
 */
@Service
public class DriverService {

    private static final Logger log = Logger.getLogger(DriverService.class.getName());
    private final DriverRepository driverRepository;

    @Autowired
    public DriverService(DriverRepository driverRepository) {
        this.driverRepository = driverRepository;
    }

    public Driver registerDriver(DriverRegistrationDTO dto) {
        if (driverRepository.existsByEmail(dto.getEmail())) {
            throw new RuntimeException("Email already registered");
        }
        Driver driver = new Driver(dto.getName(), dto.getPhoneNumber(),
                dto.getEmail(), dto.getPassword(), dto.getLicenseNumber());

        Vehicle vehicle = new Vehicle();
        vehicle.setPlateNumber(dto.getVehiclePlateNumber());
        vehicle.setModel(dto.getVehicleModel());
        vehicle.setType(dto.getVehicleType());
        vehicle.setColor(dto.getVehicleColor());
        vehicle.setYear(dto.getVehicleYear());
        driver.setVehicle(vehicle);

        Driver saved = driverRepository.save(driver);
        log.info("Driver registered: " + saved.getName() + " (" + saved.getId() + ")");
        return saved;
    }

    public Driver loginDriver(String email, String password) {
        Optional<Driver> driver = driverRepository.findByEmail(email);
        if (driver.isPresent() && driver.get().getPassword().equals(password)) {
            return driver.get();
        }
        throw new RuntimeException("Invalid email or password");
    }

    public List<Driver> findNearbyDrivers() {
        List<Driver> available = driverRepository.findByIsAvailableTrue();
        log.info("Found " + available.size() + " available drivers");
        return available;
    }

    public Driver getDriverById(String id) {
        return driverRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Driver not found with id: " + id));
    }

    public List<Driver> getAllDrivers() {
        return driverRepository.findAll();
    }

    public Driver updateAvailability(String driverId, boolean isAvailable) {
        Driver driver = getDriverById(driverId);
        driver.setIsAvailable(isAvailable);
        return driverRepository.save(driver);
    }

    public Driver updateLocation(String driverId, Double latitude, Double longitude) {
        Driver driver = getDriverById(driverId);
        driver.setCurrentLatitude(latitude);
        driver.setCurrentLongitude(longitude);
        return driverRepository.save(driver);
    }
}
