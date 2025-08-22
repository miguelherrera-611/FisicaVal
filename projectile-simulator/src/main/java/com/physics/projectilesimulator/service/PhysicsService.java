package com.physics.projectilesimulator.service;

import com.physics.projectilesimulator.dto.SimulationResultDTO;
import com.physics.projectilesimulator.dto.TrajectoryPointDTO;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.ArrayList;
import java.util.List;

@Service
public class PhysicsService {

    private static final double TIME_STEP = 0.01; // Paso de tiempo en segundos

    /**
     * Calcula la simulación completa del movimiento del proyectil
     */
    public Mono<SimulationResultDTO> calculateProjectileMotion(
            Double initialVelocity, Double launchAngle, Double initialHeight,
            Double gravity, Double airResistance, Double mass) {

        return Mono.fromCallable(() -> {
            // Convertir ángulo a radianes
            double angleRad = Math.toRadians(launchAngle);

            // Componentes iniciales de velocidad
            double vx0 = initialVelocity * Math.cos(angleRad);
            double vy0 = initialVelocity * Math.sin(angleRad);

            List<TrajectoryPointDTO> trajectoryPoints = new ArrayList<>();

            double t = 0.0;
            double x = 0.0;
            double y = initialHeight;
            double vx = vx0;
            double vy = vy0;

            double maxHeight = initialHeight;
            double flightTime = 0.0;
            double rangeDistance = 0.0;

            // Simulación numérica usando método de Euler
            while (y >= 0) {
                // Guardar punto actual
                trajectoryPoints.add(new TrajectoryPointDTO(t, x, y, vx, vy));

                // Calcular resistencia del aire
                double velocity = Math.sqrt(vx * vx + vy * vy);
                double dragForce = 0.5 * airResistance * velocity * velocity;

                // Aceleraciones
                double ax = 0.0;
                double ay = -gravity;

                if (dragForce > 0 && velocity > 0) {
                    ax = -(dragForce / mass) * (vx / velocity);
                    ay = -gravity - (dragForce / mass) * (vy / velocity);
                }

                // Actualizar velocidades
                vx += ax * TIME_STEP;
                vy += ay * TIME_STEP;

                // Actualizar posiciones
                x += vx * TIME_STEP;
                y += vy * TIME_STEP;

                // Actualizar tiempo
                t += TIME_STEP;

                // Actualizar valores máximos
                if (y > maxHeight) {
                    maxHeight = y;
                }

                flightTime = t;
                if (y >= 0) {
                    rangeDistance = x;
                }
            }

            return new SimulationResultDTO(maxHeight, rangeDistance, flightTime, trajectoryPoints);
        });
    }

    /**
     * Calcula solo los parámetros básicos sin la trayectoria completa (fórmulas analíticas)
     */
    public Mono<SimulationResultDTO> calculateBasicParameters(
            Double initialVelocity, Double launchAngle, Double initialHeight, Double gravity) {

        return Mono.fromCallable(() -> {
            double angleRad = Math.toRadians(launchAngle);
            double vx0 = initialVelocity * Math.cos(angleRad);
            double vy0 = initialVelocity * Math.sin(angleRad);

            // Tiempo de vuelo (fórmula analítica)
            double discriminant = vy0 * vy0 + 2 * gravity * initialHeight;
            double flightTime = (vy0 + Math.sqrt(discriminant)) / gravity;

            // Alcance máximo
            double rangeDistance = vx0 * flightTime;

            // Altura máxima
            double maxHeight = initialHeight + (vy0 * vy0) / (2 * gravity);

            return new SimulationResultDTO(maxHeight, rangeDistance, flightTime, new ArrayList<>());
        });
    }

    /**
     * Calcula la velocidad en un punto específico de la trayectoria
     */
    public Mono<Double> calculateVelocityAtTime(
            Double initialVelocity, Double launchAngle, Double time,
            Double gravity, Double airResistance) {

        return Mono.fromCallable(() -> {
            double angleRad = Math.toRadians(launchAngle);
            double vx0 = initialVelocity * Math.cos(angleRad);
            double vy0 = initialVelocity * Math.sin(angleRad);

            if (airResistance == 0) {
                // Sin resistencia del aire
                double vx = vx0;
                double vy = vy0 - gravity * time;
                return Math.sqrt(vx * vx + vy * vy);
            } else {
                // Con resistencia del aire (aproximación)
                double vx = vx0 * Math.exp(-airResistance * time);
                double vy = (vy0 + gravity / airResistance) * Math.exp(-airResistance * time) - gravity / airResistance;
                return Math.sqrt(vx * vx + vy * vy);
            }
        });
    }

    /**
     * Calcula la energía cinética en un punto dado
     */
    public Mono<Double> calculateKineticEnergy(Double mass, Double velocity) {
        return Mono.fromCallable(() -> 0.5 * mass * velocity * velocity);
    }

    /**
     * Calcula la energía potencial en un punto dado
     */
    public Mono<Double> calculatePotentialEnergy(Double mass, Double height, Double gravity) {
        return Mono.fromCallable(() -> mass * gravity * height);
    }

    /**
     * Genera puntos de trayectoria como un Flux reactivo
     */
    public Flux<TrajectoryPointDTO> generateTrajectoryPoints(
            Double initialVelocity, Double launchAngle, Double initialHeight,
            Double gravity, Double airResistance, Double mass) {

        return Flux.create(sink -> {
            try {
                double angleRad = Math.toRadians(launchAngle);
                double vx0 = initialVelocity * Math.cos(angleRad);
                double vy0 = initialVelocity * Math.sin(angleRad);

                double t = 0.0;
                double x = 0.0;
                double y = initialHeight;
                double vx = vx0;
                double vy = vy0;

                while (y >= 0) {
                    sink.next(new TrajectoryPointDTO(t, x, y, vx, vy));

                    // Calcular resistencia del aire
                    double velocity = Math.sqrt(vx * vx + vy * vy);
                    double dragForce = 0.5 * airResistance * velocity * velocity;

                    // Aceleraciones
                    double ax = 0.0;
                    double ay = -gravity;

                    if (dragForce > 0 && velocity > 0) {
                        ax = -(dragForce / mass) * (vx / velocity);
                        ay = -gravity - (dragForce / mass) * (vy / velocity);
                    }

                    // Actualizar velocidades y posiciones
                    vx += ax * TIME_STEP;
                    vy += ay * TIME_STEP;
                    x += vx * TIME_STEP;
                    y += vy * TIME_STEP;
                    t += TIME_STEP;
                }

                sink.complete();
            } catch (Exception e) {
                sink.error(e);
            }
        });
    }
}