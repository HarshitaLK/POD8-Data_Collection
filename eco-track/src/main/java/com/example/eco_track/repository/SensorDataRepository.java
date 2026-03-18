package com.example.eco_track.repository;

import com.example.eco_track.entity.SensorData;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SensorDataRepository extends JpaRepository<SensorData,Long> {
}