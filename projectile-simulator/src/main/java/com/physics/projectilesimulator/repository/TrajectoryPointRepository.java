// TrajectoryPointRepository.java
package com.physics.projectilesimulator.repository;

import com.physics.projectilesimulator.model.TrajectoryPoint;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public interface TrajectoryPointRepository extends R2dbcRepository<TrajectoryPoint, Long> {

    Flux<TrajectoryPoint> findBySimulationIdOrderByTimePoint(Long simulationId);

    @Query("DELETE FROM trajectory_points WHERE simulation_id = :simulationId")
    Mono<Void> deleteBySimulationId(Long simulationId);

    @Query("SELECT * FROM trajectory_points WHERE simulation_id = :simulationId AND time_point BETWEEN :startTime AND :endTime ORDER BY time_point")
    Flux<TrajectoryPoint> findBySimulationIdAndTimeRange(Long simulationId, Double startTime, Double endTime);

    @Query("SELECT COUNT(*) FROM trajectory_points WHERE simulation_id = :simulationId")
    Mono<Long> countBySimulationId(Long simulationId);
}