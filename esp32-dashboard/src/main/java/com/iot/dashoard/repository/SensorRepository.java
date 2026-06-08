package com.iot.dashoard.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.iot.dashoard.model.SensorData;

public interface SensorRepository extends JpaRepository<SensorData, Long> {

    @Query(value = """
        SELECT * FROM sensor_data
        WHERE DATE(fecha) = CURRENT_DATE
        ORDER BY fecha DESC
        LIMIT 1
    """, nativeQuery = true)
    Optional<SensorData> findLastToday();
}