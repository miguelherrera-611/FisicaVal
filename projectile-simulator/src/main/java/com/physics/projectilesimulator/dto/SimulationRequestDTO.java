// SimulationRequestDTO.java
package com.physics.projectilesimulator.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

public class SimulationRequestDTO {

    @NotBlank(message = "El nombre no puede estar vacío")
    private String name;

    @NotNull(message = "La velocidad inicial es requerida")
    @Positive(message = "La velocidad inicial debe ser positiva")
    private Double initialVelocity;

    @NotNull(message = "El ángulo de lanzamiento es requerido")
    private Double launchAngle;

    @PositiveOrZero(message = "La altura inicial no puede ser negativa")
    private Double initialHeight = 0.0;

    @Positive(message = "La gravedad debe ser positiva")
    private Double gravity = 9.81;

    @PositiveOrZero(message = "La resistencia del aire no puede ser negativa")
    private Double airResistance = 0.0;

    @Positive(message = "La masa debe ser positiva")
    private Double mass = 1.0;

    // Constructores
    public SimulationRequestDTO() {}

    public SimulationRequestDTO(String name, Double initialVelocity, Double launchAngle) {
        this.name = name;
        this.initialVelocity = initialVelocity;
        this.launchAngle = launchAngle;
    }

    // Getters y Setters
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
}