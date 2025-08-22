// ProjectileSimulation.java
package com.physics.projectilesimulator.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import java.time.LocalDateTime;

@Table("projectile_simulations")
public class ProjectileSimulation {

    @Id
    private Long id;

    @NotBlank(message = "El nombre no puede estar vacío")
    private String name;

    @NotNull(message = "La velocidad inicial es requerida")
    @Positive(message = "La velocidad inicial debe ser positiva")
    @Column("initial_velocity")
    private Double initialVelocity;

    @NotNull(message = "El ángulo de lanzamiento es requerido")
    @Column("launch_angle")
    private Double launchAngle;

    @PositiveOrZero(message = "La altura inicial no puede ser negativa")
    @Column("initial_height")
    private Double initialHeight = 0.0;

    @Positive(message = "La gravedad debe ser positiva")
    private Double gravity = 9.81;

    @PositiveOrZero(message = "La resistencia del aire no puede ser negativa")
    @Column("air_resistance")
    private Double airResistance = 0.0;

    @Positive(message = "La masa debe ser positiva")
    private Double mass = 1.0;

    @Column("max_height")
    private Double maxHeight;

    @Column("range_distance")
    private Double rangeDistance;

    @Column("flight_time")
    private Double flightTime;

    @Column("created_at")
    private LocalDateTime createdAt;

    @Column("updated_at")
    private LocalDateTime updatedAt;

    // Constructores
    public ProjectileSimulation() {}

    public ProjectileSimulation(String name, Double initialVelocity, Double launchAngle) {
        this.name = name;
        this.initialVelocity = initialVelocity;
        this.launchAngle = launchAngle;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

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

