package com.example.eco_track.controller;

import com.example.eco_track.dto.SensorDataDTO;
import com.example.eco_track.service.SensorDataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/sensordata")
public class SensorDataController {

    @Autowired
    private SensorDataService service;

    @PostMapping
    public SensorDataDTO create(@RequestBody SensorDataDTO dto){
        return service.createData(dto);
    }

    @GetMapping
    public List<SensorDataDTO> getAll(){
        return service.getAllData();
    }

    @GetMapping("/{id}")
    public SensorDataDTO getById(@PathVariable Long id){
        return service.getDataById(id);
    }

    @PutMapping("/{id}")
    public SensorDataDTO update(@PathVariable Long id,@RequestBody SensorDataDTO dto){
        return service.updateData(id,dto);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id){
        service.deleteData(id);
        return "Sensor Data deleted";
    }
}