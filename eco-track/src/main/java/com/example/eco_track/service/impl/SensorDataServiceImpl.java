package com.example.eco_track.service.impl;

import com.example.eco_track.dto.SensorDataDTO;
import com.example.eco_track.entity.SensorData;
import com.example.eco_track.entity.Analysis;
import com.example.eco_track.exception.ResourceNotFoundException;
import com.example.eco_track.repository.AnalysisRepository;
import com.example.eco_track.repository.SensorDataRepository;
import com.example.eco_track.service.SensorDataService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SensorDataServiceImpl implements SensorDataService {

    @Autowired
    private SensorDataRepository repository;

    @Autowired
    private AnalysisRepository analysisRepository;

    // ---------------- SENSOR VALUE ANALYSIS ----------------

    private String analyzeSensorValues(String parametersJSON) {

        try {

            ObjectMapper mapper = new ObjectMapper();
            JsonNode node = mapper.readTree(parametersJSON);

            if (node.has("pm2_5")) {

                int pm = node.get("pm2_5").asInt();

                if (pm < 50)
                    return "Air Quality Good";
                else if (pm <= 100)
                    return "Air Quality Moderate";
                else
                    return "Air Quality Poor";
            }

            if (node.has("temperature")) {

                int temp = node.get("temperature").asInt();

                if (temp > 40)
                    return "Heat Alert";
            }

        } catch (Exception e) {
            return "Analysis Error";
        }

        return "Normal";
    }

    // ---------------- CREATE SENSOR DATA ----------------

    @Override
    public SensorDataDTO createData(SensorDataDTO dto) {

        SensorData data = new SensorData();
        data.setSensorID(dto.getSensorID());
        data.setParametersJSON(dto.getParametersJSON());
        data.setTimestamp(dto.getTimestamp());

        SensorData saved = repository.save(data);

        // ----------- RUN ANALYSIS LOGIC -----------

        String result = analyzeSensorValues(saved.getParametersJSON());

        Analysis analysis = new Analysis();
        analysis.setDataID(saved.getDataID());
        analysis.setScientistID(1L); // example scientist
        analysis.setFindings(result);
        analysis.setDate(LocalDate.now());
        analysis.setStatus("Completed");

        analysisRepository.save(analysis);

        dto.setDataID(saved.getDataID());

        return dto;
    }

    // ---------------- GET ALL DATA ----------------

    @Override
    public List<SensorDataDTO> getAllData() {

        return repository.findAll()
                .stream()
                .map(data -> {

                    SensorDataDTO dto = new SensorDataDTO();

                    dto.setDataID(data.getDataID());
                    dto.setSensorID(data.getSensorID());
                    dto.setParametersJSON(data.getParametersJSON());
                    dto.setTimestamp(data.getTimestamp());

                    return dto;

                }).collect(Collectors.toList());
    }

    // ---------------- GET BY ID ----------------

    @Override
    public SensorDataDTO getDataById(Long id) {

        SensorData data = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Sensor Data not found"));

        SensorDataDTO dto = new SensorDataDTO();

        dto.setDataID(data.getDataID());
        dto.setSensorID(data.getSensorID());
        dto.setParametersJSON(data.getParametersJSON());
        dto.setTimestamp(data.getTimestamp());

        return dto;
    }

    // ---------------- UPDATE ----------------

    @Override
    public SensorDataDTO updateData(Long id, SensorDataDTO dto) {

        SensorData data = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Sensor Data not found"));

        data.setSensorID(dto.getSensorID());
        data.setParametersJSON(dto.getParametersJSON());
        data.setTimestamp(dto.getTimestamp());

        repository.save(data);

        return dto;
    }

    // ---------------- DELETE ----------------

    @Override
    public void deleteData(Long id) {

        repository.deleteById(id);

    }
}