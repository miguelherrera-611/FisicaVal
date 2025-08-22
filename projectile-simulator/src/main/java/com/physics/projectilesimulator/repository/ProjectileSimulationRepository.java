// ProjectileSimulationRepository.java
package com.physics.projectilesimulator.repository;

import com.physics.projectilesimulator.model.ProjectileSimulation;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public interface ProjectileSimulationRepository extends R2dbcRepository<ProjectileSimulation, Long> {

    Flux<ProjectileSimulation> findByNameContainingIgnoreCase(String name);

    @Query("SELECT * FROM projectile_simulations ORDER BY created_at DESC LIMIT :limit")
    Flux<ProjectileSimulation> findRecentSimulations(int limit);

    @Query("SELECT * FROM projectile_simulations WHERE initial_velocity BETWEEN :minVel AND :maxVel")
    Flux<ProjectileSimulation> findByVelocityRange(Double minVel, Double maxVel);

    @Query("SELECT * FROM projectile_simulations WHERE launch_angle BETWEEN :minAngle AND :maxAngle")
    Flux<ProjectileSimulation> findByAngleRange(Double minAngle, Double maxAngle);
}

