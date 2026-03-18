package com.example.eco_track.service;

import com.example.eco_track.dto.SensorDataDTO;

import java.util.List;

public interface SensorDataService {

    SensorDataDTO createData(SensorDataDTO dto);

    List<SensorDataDTO> getAllData();

    SensorDataDTO getDataById(Long id);

    SensorDataDTO updateData(Long id, SensorDataDTO dto);

    void deleteData(Long id);
}