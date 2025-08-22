package com.physics.projectilesimulator.service;

import com.physics.projectilesimulator.dto.ProjectileSimulationDTO;
import com.physics.projectilesimulator.dto.SimulationRequestDTO;
import com.physics.projectilesimulator.dto.SimulationResultDTO;
import com.physics.projectilesimulator.dto.TrajectoryPointDTO;
import com.physics.projectilesimulator.model.ProjectileSimulation;
import com.physics.projectilesimulator.model.TrajectoryPoint;
import com.physics.projectilesimulator.repository.ProjectileSimulationRepository;
import com.physics.projectilesimulator.repository.TrajectoryPointRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Service
@Transactional
public class SimulationService {

    private final ProjectileSimulationRepository simulationRepository;
    private final TrajectoryPointRepository trajectoryPointRepository;
    private final PhysicsService physicsService;

    @Autowired
    public SimulationService(ProjectileSimulationRepository simulationRepository,
                             TrajectoryPointRepository trajectoryPointRepository,
                             PhysicsService physicsService) {
        this.simulationRepository = simulationRepository;
        this.trajectoryPointRepository = trajectoryPointRepository;
        this.physicsService = physicsService;
    }

    /**
     * Crear una nueva simulación completa
     */
    public Mono<ProjectileSimulationDTO> createSimulation(SimulationRequestDTO request) {
        return physicsService.calculateProjectileMotion(
                        request.getInitialVelocity(),
                        request.getLaunchAngle(),
                        request.getInitialHeight(),
                        request.getGravity(),
                        request.getAirResistance(),
                        request.getMass()
                )
                .flatMap(result -> {
                    // Crear entidad de simulación
                    ProjectileSimulation simulation = new ProjectileSimulation();
                    simulation.setName(request.getName());
                    simulation.setInitialVelocity(request.getInitialVelocity());
                    simulation.setLaunchAngle(request.getLaunchAngle());
                    simulation.setInitialHeight(request.getInitialHeight());
                    simulation.setGravity(request.getGravity());
                    simulation.setAirResistance(request.getAirResistance());
                    simulation.setMass(request.getMass());
                    simulation.setMaxHeight(result.getMaxHeight());
                    simulation.setRangeDistance(result.getRangeDistance());
                    simulation.setFlightTime(result.getFlightTime());
                    simulation.setCreatedAt(LocalDateTime.now());
                    simulation.setUpdatedAt(LocalDateTime.now());

                    // Guardar simulación
                    return simulationRepository.save(simulation)
                            .flatMap(savedSimulation -> {
                                // Guardar puntos de trayectoria
                                Flux<TrajectoryPoint> trajectoryPoints = Flux.fromIterable(result.getTrajectoryPoints())
                                        .map(point -> new TrajectoryPoint(
                                                savedSimulation.getId(),
                                                point.getTime(),
                                                point.getX(),
                                                point.getY(),
                                                point.getVelocityX(),
                                                point.getVelocityY()
                                        ));

                                return trajectoryPointRepository.saveAll(trajectoryPoints)
                                        .then(Mono.just(convertToDTO(savedSimulation)));
                            });
                });
    }

    /**
     * Obtener todas las simulaciones
     */
    public Flux<ProjectileSimulationDTO> getAllSimulations() {
        return simulationRepository.findAll()
                .map(this::convertToDTO);
    }

    /**
     * Obtener simulación por ID
     */
    public Mono<ProjectileSimulationDTO> getSimulationById(Long id) {
        return simulationRepository.findById(id)
                .map(this::convertToDTO);
    }

    /**
     * Obtener trayectoria de una simulación
     */
    public Flux<TrajectoryPointDTO> getTrajectoryPoints(Long simulationId) {
        return trajectoryPointRepository.findBySimulationIdOrderByTimePoint(simulationId)
                .map(point -> new TrajectoryPointDTO(
                        point.getTimePoint(),
                        point.getXPosition(),
                        point.getYPosition(),
                        point.getVelocityX(),
                        point.getVelocityY()
                ));
    }

    /**
     * Buscar simulaciones por nombre
     */
    public Flux<ProjectileSimulationDTO> searchSimulationsByName(String name) {
        return simulationRepository.findByNameContainingIgnoreCase(name)
                .map(this::convertToDTO);
    }

    /**
     * Obtener simulaciones recientes
     */
    public Flux<ProjectileSimulationDTO> getRecentSimulations(int limit) {
        return simulationRepository.findRecentSimulations(limit)
                .map(this::convertToDTO);
    }

    /**
     * Calcular solo resultados sin guardar
     */
    public Mono<SimulationResultDTO> calculateOnly(SimulationRequestDTO request) {
        return physicsService.calculateProjectileMotion(
                request.getInitialVelocity(),
                request.getLaunchAngle(),
                request.getInitialHeight(),
                request.getGravity(),
                request.getAirResistance(),
                request.getMass()
        );
    }

    /**
     * Eliminar simulación
     */
    public Mono<Void> deleteSimulation(Long id) {
        return trajectoryPointRepository.deleteBySimulationId(id)
                .then(simulationRepository.deleteById(id));
    }

    /**
     * Actualizar simulación
     */
    public Mono<ProjectileSimulationDTO> updateSimulation(Long id, SimulationRequestDTO request) {
        return simulationRepository.findById(id)
                .flatMap(simulation -> {
                    simulation.setName(request.getName());
                    simulation.setInitialVelocity(request.getInitialVelocity());
                    simulation.setLaunchAngle(request.getLaunchAngle());
                    simulation.setInitialHeight(request.getInitialHeight());
                    simulation.setGravity(request.getGravity());
                    simulation.setAirResistance(request.getAirResistance());
                    simulation.setMass(request.getMass());
                    simulation.setUpdatedAt(LocalDateTime.now());

                    // Recalcular resultados
                    return physicsService.calculateProjectileMotion(
                                    request.getInitialVelocity(),
                                    request.getLaunchAngle(),
                                    request.getInitialHeight(),
                                    request.getGravity(),
                                    request.getAirResistance(),
                                    request.getMass()
                            )
                            .flatMap(result -> {
                                simulation.setMaxHeight(result.getMaxHeight());
                                simulation.setRangeDistance(result.getRangeDistance());
                                simulation.setFlightTime(result.getFlightTime());

                                return simulationRepository.save(simulation)
                                        .flatMap(savedSimulation -> {
                                            // Eliminar puntos anteriores y guardar nuevos
                                            return trajectoryPointRepository.deleteBySimulationId(id)
                                                    .then(
                                                            Flux.fromIterable(result.getTrajectoryPoints())
                                                                    .map(point -> new TrajectoryPoint(
                                                                            savedSimulation.getId(),
                                                                            point.getTime(),
                                                                            point.getX(),
                                                                            point.getY(),
                                                                            point.getVelocityX(),
                                                                            point.getVelocityY()
                                                                    ))
                                                                    .collectList()
                                                                    .flatMapMany(trajectoryPointRepository::saveAll)
                                                                    .then(Mono.just(convertToDTO(savedSimulation)))
                                                    );
                                        });
                            });
                });
    }

    /**
     * Buscar por rango de velocidad
     */
    public Flux<ProjectileSimulationDTO> findByVelocityRange(Double minVel, Double maxVel) {
        return simulationRepository.findByVelocityRange(minVel, maxVel)
                .map(this::convertToDTO);
    }

    /**
     * Buscar por rango de ángulo
     */
    public Flux<ProjectileSimulationDTO> findByAngleRange(Double minAngle, Double maxAngle) {
        return simulationRepository.findByAngleRange(minAngle, maxAngle)
                .map(this::convertToDTO);
    }

    /**
     * Convertir entidad a DTO
     */
    private ProjectileSimulationDTO convertToDTO(ProjectileSimulation simulation) {
        ProjectileSimulationDTO dto = new ProjectileSimulationDTO();
        dto.setId(simulation.getId());
        dto.setName(simulation.getName());
        dto.setInitialVelocity(simulation.getInitialVelocity());
        dto.setLaunchAngle(simulation.getLaunchAngle());
        dto.setInitialHeight(simulation.getInitialHeight());
        dto.setGravity(simulation.getGravity());
        dto.setAirResistance(simulation.getAirResistance());
        dto.setMass(simulation.getMass());
        dto.setMaxHeight(simulation.getMaxHeight());
        dto.setRangeDistance(simulation.getRangeDistance());
        dto.setFlightTime(simulation.getFlightTime());
        dto.setCreatedAt(simulation.getCreatedAt());
        dto.setUpdatedAt(simulation.getUpdatedAt());
        return dto;
    }
}