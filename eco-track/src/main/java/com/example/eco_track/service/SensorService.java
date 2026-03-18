package com.example.eco_track.service;

import com.example.eco_track.dto.SensorDTO;

import java.util.List;

public interface SensorService {

    SensorDTO createSensor(SensorDTO dto);

    List<SensorDTO> getAllSensors();

    SensorDTO getSensorById(Long id);

    SensorDTO updateSensor(Long id, SensorDTO dto);

    void deleteSensor(Long id);
}