package com.urbanglide.config;

import com.urbanglide.dto.DriverRegistrationDTO;
import com.urbanglide.dto.UserRegistrationDTO;
import com.urbanglide.model.enums.VehicleType;
import com.urbanglide.service.DriverService;
import com.urbanglide.service.UserService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.util.logging.Logger;

/**
 * Data Initializer - Seeds the database with sample data for testing
 */
@Configuration
public class DataInitializer {

    private static final Logger log = Logger.getLogger(DataInitializer.class.getName());

    @Bean
    CommandLineRunner initDatabase(UserService userService, DriverService driverService) {
        return args -> {
            log.info("=== Initializing Sample Data ===");

            try {
                UserRegistrationDTO user1 = new UserRegistrationDTO();
                user1.setName("Sarah Johnson");
                user1.setPhoneNumber("+91-9876543210");
                user1.setEmail("sarah@example.com");
                user1.setPassword("password123");
                userService.registerUser(user1);

                UserRegistrationDTO user2 = new UserRegistrationDTO();
                user2.setName("pranav");
                user2.setPhoneNumber("+91-9876543211");
                user2.setEmail("pranav@gmail.com");
                user2.setPassword("pranav");
                userService.registerUser(user2);

                UserRegistrationDTO user3 = new UserRegistrationDTO();
                user3.setName("Priya Sharma");
                user3.setPhoneNumber("+91-9876543212");
                user3.setEmail("priya@example.com");
                user3.setPassword("password123");
                userService.registerUser(user3);

                DriverRegistrationDTO driver1 = new DriverRegistrationDTO();
                driver1.setName("Mark Wilson");
                driver1.setPhoneNumber("+91-8765432100");
                driver1.setEmail("mark@example.com");
                driver1.setPassword("password123");
                driver1.setLicenseNumber("DL-2024-001");
                driver1.setVehiclePlateNumber("KA-01-AB-1234");
                driver1.setVehicleModel("Swift Dzire");
                driver1.setVehicleType(VehicleType.SEDAN);
                driver1.setVehicleColor("White");
                driver1.setVehicleYear(2023);
                driverService.registerDriver(driver1);

                DriverRegistrationDTO driver2 = new DriverRegistrationDTO();
                driver2.setName("Amir Khan");
                driver2.setPhoneNumber("+91-8765432101");
                driver2.setEmail("amir@example.com");
                driver2.setPassword("password123");
                driver2.setLicenseNumber("DL-2024-002");
                driver2.setVehiclePlateNumber("KA-02-CD-5678");
                driver2.setVehicleModel("Toyota Innova");
                driver2.setVehicleType(VehicleType.SUV);
                driver2.setVehicleColor("Silver");
                driver2.setVehicleYear(2022);
                driverService.registerDriver(driver2);

                DriverRegistrationDTO driver3 = new DriverRegistrationDTO();
                driver3.setName("Ravi Patel");
                driver3.setPhoneNumber("+91-8765432102");
                driver3.setEmail("ravi@example.com");
                driver3.setPassword("password123");
                driver3.setLicenseNumber("DL-2024-003");
                driver3.setVehiclePlateNumber("KA-03-EF-9012");
                driver3.setVehicleModel("Honda City");
                driver3.setVehicleType(VehicleType.SEDAN);
                driver3.setVehicleColor("Black");
                driver3.setVehicleYear(2024);
                driverService.registerDriver(driver3);

                log.info("=== Sample Data Initialized Successfully ===");
            } catch (Exception e) {
                log.warning("Sample data already exists or error: " + e.getMessage());
            }
        };
    }
}
