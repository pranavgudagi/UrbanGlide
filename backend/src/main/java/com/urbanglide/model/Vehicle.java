package com.urbanglide.model;

import com.urbanglide.model.enums.VehicleType;
import jakarta.persistence.*;

/**
 * Vehicle Entity (from Class Diagram)
 * 
 * SOLID: Single Responsibility - Only vehicle data management
 * GRASP: Information Expert - Vehicle knows its own details
 */
@Entity
@Table(name = "vehicle")
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(nullable = false, unique = true)
    private String plateNumber;

    @Column(nullable = false)
    private String model;

    @Enumerated(EnumType.STRING)
    @Column(name = "vehicle_type", nullable = false)
    private VehicleType type;

    @Column
    private String color;

    @Column(name = "vehicle_year")
    private Integer year;

    public Vehicle() {}

    public Vehicle(String id, String plateNumber, String model, VehicleType type, String color, Integer year) {
        this.id = id;
        this.plateNumber = plateNumber;
        this.model = model;
        this.type = type;
        this.color = color;
        this.year = year;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getPlateNumber() { return plateNumber; }
    public void setPlateNumber(String plateNumber) { this.plateNumber = plateNumber; }
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    public VehicleType getType() { return type; }
    public void setType(VehicleType type) { this.type = type; }
    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }
    public Integer getYear() { return year; }
    public void setYear(Integer year) { this.year = year; }

    public String getDetails() {
        return String.format("%s %s (%s) - %s [%s]",
            color != null ? color : "", model, year != null ? year : "N/A",
            plateNumber, type);
    }
}
