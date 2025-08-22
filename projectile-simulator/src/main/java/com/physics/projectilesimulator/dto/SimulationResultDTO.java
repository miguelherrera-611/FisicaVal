// SimulationResultDTO.java
package com.physics.projectilesimulator.dto;

import java.util.List;

public class SimulationResultDTO {

    private Double maxHeight;
    private Double rangeDistance;
    private Double flightTime;
    private List<TrajectoryPointDTO> trajectoryPoints;

    // Constructores
    public SimulationResultDTO() {}

    public SimulationResultDTO(Double maxHeight, Double rangeDistance, Double flightTime,
                               List<TrajectoryPointDTO> trajectoryPoints) {
        this.maxHeight = maxHeight;
        this.rangeDistance = rangeDistance;
        this.flightTime = flightTime;
        this.trajectoryPoints = trajectoryPoints;
    }

    // Getters y Setters
    public Double getMaxHeight() { return maxHeight; }
    public void setMaxHeight(Double maxHeight) { this.maxHeight = maxHeight; }

    public Double getRangeDistance() { return rangeDistance; }
    public void setRangeDistance(Double rangeDistance) { this.rangeDistance = rangeDistance; }

    public Double getFlightTime() { return flightTime; }
    public void setFlightTime(Double flightTime) { this.flightTime = flightTime; }

    public List<TrajectoryPointDTO> getTrajectoryPoints() { return trajectoryPoints; }
    public void setTrajectoryPoints(List<TrajectoryPointDTO> trajectoryPoints) { this.trajectoryPoints = trajectoryPoints; }
}
