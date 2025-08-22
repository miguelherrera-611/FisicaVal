package com.physics.projectilesimulator.controller;

import com.physics.projectilesimulator.dto.ProjectileSimulationDTO;
import com.physics.projectilesimulator.dto.SimulationRequestDTO;
import com.physics.projectilesimulator.dto.SimulationResultDTO;
import com.physics.projectilesimulator.dto.TrajectoryPointDTO;
import com.physics.projectilesimulator.service.SimulationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/projectiles")
@CrossOrigin(origins = "*")
public class ProjectileController {

    private final SimulationService simulationService;

    @Autowired
    public ProjectileController(SimulationService simulationService) {
        this.simulationService = simulationService;
    }

    /**
     * Crear una nueva simulación
     */
    @PostMapping
    public Mono<ResponseEntity<ProjectileSimulationDTO>> createSimulation(
            @Valid @RequestBody SimulationRequestDTO request) {
        return simulationService.createSimulation(request)
                .map(simulation -> ResponseEntity.status(HttpStatus.CREATED).body(simulation))
                .onErrorReturn(ResponseEntity.status(HttpStatus.BAD_REQUEST).build());
    }

    /**
     * Obtener todas las simulaciones
     */
    @GetMapping
    public Flux<ProjectileSimulationDTO> getAllSimulations() {
        return simulationService.getAllSimulations();
    }

    /**
     * Obtener simulación por ID
     */
    @GetMapping("/{id}")
    public Mono<ResponseEntity<ProjectileSimulationDTO>> getSimulationById(@PathVariable Long id) {
        return simulationService.getSimulationById(id)
                .map(simulation -> ResponseEntity.ok(simulation))
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    /**
     * Obtener trayectoria de una simulación
     */
    @GetMapping("/{id}/trajectory")
    public Flux<TrajectoryPointDTO> getTrajectoryPoints(@PathVariable Long id) {
        return simulationService.getTrajectoryPoints(id);
    }

    /**
     * Calcular simulación sin guardar
     */
    @PostMapping("/calculate")
    public Mono<ResponseEntity<SimulationResultDTO>> calculateProjectile(
            @Valid @RequestBody SimulationRequestDTO request) {
        return simulationService.calculateOnly(request)
                .map(result -> ResponseEntity.ok(result))
                .onErrorReturn(ResponseEntity.status(HttpStatus.BAD_REQUEST).build());
    }

    /**
     * Buscar simulaciones por nombre
     */
    @GetMapping("/search")
    public Flux<ProjectileSimulationDTO> searchSimulations(@RequestParam String name) {
        return simulationService.searchSimulationsByName(name);
    }

    /**
     * Obtener simulaciones recientes
     */
    @GetMapping("/recent")
    public Flux<ProjectileSimulationDTO> getRecentSimulations(
            @RequestParam(defaultValue = "10") int limit) {
        return simulationService.getRecentSimulations(limit);
    }

    /**
     * Actualizar simulación
     */
    @PutMapping("/{id}")
    public Mono<ResponseEntity<ProjectileSimulationDTO>> updateSimulation(
            @PathVariable Long id, @Valid @RequestBody SimulationRequestDTO request) {
        return simulationService.updateSimulation(id, request)
                .map(simulation -> ResponseEntity.ok(simulation))
                .defaultIfEmpty(ResponseEntity.notFound().build())
                .onErrorReturn(ResponseEntity.status(HttpStatus.BAD_REQUEST).build());
    }

    /**
     * Eliminar simulación
     */
    @DeleteMapping("/{id}")
    public Mono<ResponseEntity<Void>> deleteSimulation(@PathVariable Long id) {
        return simulationService.deleteSimulation(id)
                .then(Mono.just(ResponseEntity.noContent().<Void>build()))
                .onErrorReturn(ResponseEntity.notFound().build());
    }

    /**
     * Buscar por rango de velocidad
     */
    @GetMapping("/velocity-range")
    public Flux<ProjectileSimulationDTO> findByVelocityRange(
            @RequestParam Double minVel, @RequestParam Double maxVel) {
        return simulationService.findByVelocityRange(minVel, maxVel);
    }

    /**
     * Buscar por rango de ángulo
     */
    @GetMapping("/angle-range")
    public Flux<ProjectileSimulationDTO> findByAngleRange(
            @RequestParam Double minAngle, @RequestParam Double maxAngle) {
        return simulationService.findByAngleRange(minAngle, maxAngle);
    }

    /**
     * Endpoint para verificar el estado de la API
     */
    @GetMapping("/health")
    public Mono<ResponseEntity<String>> healthCheck() {
        return Mono.just(ResponseEntity.ok("Projectile Simulator API is running!"));
    }

    /**
     * Streaming de puntos de trayectoria en tiempo real
     */
    @GetMapping(value = "/stream/{id}/trajectory", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<TrajectoryPointDTO> streamTrajectoryPoints(@PathVariable Long id) {
        return simulationService.getTrajectoryPoints(id)
                .delayElements(java.time.Duration.ofMillis(100)); // Simular streaming
    }
}