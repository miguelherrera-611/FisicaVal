// TrajectoryPointDTO.java
package com.physics.projectilesimulator.dto;

public class TrajectoryPointDTO {

    private Double time;
    private Double x;
    private Double y;
    private Double velocityX;
    private Double velocityY;

    // Constructores
    public TrajectoryPointDTO() {}

    public TrajectoryPointDTO(Double time, Double x, Double y, Double velocityX, Double velocityY) {
        this.time = time;
        this.x = x;
        this.y = y;
        this.velocityX = velocityX;
        this.velocityY = velocityY;
    }

    // Getters y Setters
    public Double getTime() { return time; }
    public void setTime(Double time) { this.time = time; }

    public Double getX() { return x; }
    public void setX(Double x) { this.x = x; }

    public Double getY() { return y; }
    public void setY(Double y) { this.y = y; }

    public Double getVelocityX() { return velocityX; }
    public void setVelocityX(Double velocityX) { this.velocityX = velocityX; }

    public Double getVelocityY() { return velocityY; }
    public void setVelocityY(Double velocityY) { this.velocityY = velocityY; }
}
