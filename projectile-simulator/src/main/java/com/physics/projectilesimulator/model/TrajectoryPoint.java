// TrajectoryPoint.java
package com.physics.projectilesimulator.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Table("trajectory_points")
public class TrajectoryPoint {

    @Id
    private Long id;

    @Column("simulation_id")
    private Long simulationId;

    @Column("time_point")
    private Double timePoint;

    @Column("x_position")
    private Double xPosition;

    @Column("y_position")
    private Double yPosition;

    @Column("velocity_x")
    private Double velocityX;

    @Column("velocity_y")
    private Double velocityY;

    // Constructores
    public TrajectoryPoint() {}

    public TrajectoryPoint(Long simulationId, Double timePoint, Double xPosition,
                           Double yPosition, Double velocityX, Double velocityY) {
        this.simulationId = simulationId;
        this.timePoint = timePoint;
        this.xPosition = xPosition;
        this.yPosition = yPosition;
        this.velocityX = velocityX;
        this.velocityY = velocityY;
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getSimulationId() { return simulationId; }
    public void setSimulationId(Long simulationId) { this.simulationId = simulationId; }

    public Double getTimePoint() { return timePoint; }
    public void setTimePoint(Double timePoint) { this.timePoint = timePoint; }

    public Double getXPosition() { return xPosition; }
    public void setXPosition(Double xPosition) { this.xPosition = xPosition; }

    public Double getYPosition() { return yPosition; }
    public void setYPosition(Double yPosition) { this.yPosition = yPosition; }

    public Double getVelocityX() { return velocityX; }
    public void setVelocityX(Double velocityX) { this.velocityX = velocityX; }

    public Double getVelocityY() { return velocityY; }
    public void setVelocityY(Double velocityY) { this.velocityY = velocityY; }
}