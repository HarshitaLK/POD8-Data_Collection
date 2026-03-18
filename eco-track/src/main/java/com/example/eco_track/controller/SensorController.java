package com.example.eco_track.controller;

import com.example.eco_track.dto.SensorDTO;
import com.example.eco_track.service.SensorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sensors")
public class SensorController {

    @Autowired
    private SensorService service;

    @PostMapping
    public SensorDTO create(@RequestBody SensorDTO dto){
        return service.createSensor(dto);
    }

    @GetMapping
    public List<SensorDTO> getAll(){
        return service.getAllSensors();
    }

    @GetMapping("/{id}")
    public SensorDTO getById(@PathVariable Long id){
        return service.getSensorById(id);
    }

    @PutMapping("/{id}")
    public SensorDTO update(@PathVariable Long id,@RequestBody SensorDTO dto){
        return service.updateSensor(id,dto);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id){
        service.deleteSensor(id);
        return "Sensor deleted";
    }
}