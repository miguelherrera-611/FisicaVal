// ProjectileSimulationDTO.java
package com.physics.projectilesimulator.dto;

import java.time.LocalDateTime;

public class ProjectileSimulationDTO {

    private Long id;
    private String name;
    private Double initialVelocity;
    private Double launchAngle;
    private Double initialHeight;
    private Double gravity;
    private Double airResistance;
    private Double mass;
    private Double maxHeight;
    private Double rangeDistance;
    private Double flightTime;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Constructores
    public ProjectileSimulationDTO() {}

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Double getInitialVelocity() { return initialVelocity; }
    public void setInitialVelocity(Double initialVelocity) { this.initialVelocity = initialVelocity; }

    public Double getLaunchAngle() { return launchAngle; }
    public void setLaunchAngle(Double launchAngle) { this.launchAngle = launchAngle; }

    public Double getInitialHeight() { return initialHeight; }
    public void setInitialHeight(Double initialHeight) { this.initialHeight = initialHeight; }

    public Double getGravity() { return gravity; }
    public void setGravity(Double gravity) { this.gravity = gravity; }

    public Double getAirResistance() { return airResistance; }
    public void setAirResistance(Double airResistance) { this.airResistance = airResistance; }

    public Double getMass() { return mass; }
    public void setMass(Double mass) { this.mass = mass; }

    public Double getMaxHeight() { return maxHeight; }
    public void setMaxHeight(Double maxHeight) { this.maxHeight = maxHeight; }

    public Double getRangeDistance() { return rangeDistance; }
    public void setRangeDistance(Double rangeDistance) { this.rangeDistance = rangeDistance; }

    public Double getFlightTime() { return flightTime; }
    public void setFlightTime(Double flightTime) { this.flightTime = flightTime; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}