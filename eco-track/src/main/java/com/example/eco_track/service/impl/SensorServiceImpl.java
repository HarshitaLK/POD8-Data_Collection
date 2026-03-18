package com.example.eco_track.service.impl;

import com.example.eco_track.dto.SensorDTO;
import com.example.eco_track.entity.Sensor;
import com.example.eco_track.exception.ResourceNotFoundException;
import com.example.eco_track.repository.SensorRepository;
import com.example.eco_track.service.SensorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SensorServiceImpl implements SensorService {

    @Autowired
    private SensorRepository repository;

    public SensorDTO createSensor(SensorDTO dto){

        Sensor sensor=new Sensor();
        sensor.setLocation(dto.getLocation());
        sensor.setType(dto.getType());
        sensor.setStatus(dto.getStatus());

        Sensor saved=repository.save(sensor);

        dto.setSensorID(saved.getSensorID());
        return dto;
    }

    public List<SensorDTO> getAllSensors(){

        List<Sensor> sensors=repository.findAll();

        return sensors.stream().map(s->{
            SensorDTO dto=new SensorDTO();
            dto.setSensorID(s.getSensorID());
            dto.setLocation(s.getLocation());
            dto.setType(s.getType());
            dto.setStatus(s.getStatus());
            return dto;
        }).toList();
    }

    public SensorDTO getSensorById(Long id){

        Sensor sensor=repository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Sensor not found"));

        SensorDTO dto=new SensorDTO();
        dto.setSensorID(sensor.getSensorID());
        dto.setLocation(sensor.getLocation());
        dto.setType(sensor.getType());
        dto.setStatus(sensor.getStatus());

        return dto;
    }

    public SensorDTO updateSensor(Long id,SensorDTO dto){

        Sensor sensor=repository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Sensor not found"));

        sensor.setLocation(dto.getLocation());
        sensor.setType(dto.getType());
        sensor.setStatus(dto.getStatus());

        repository.save(sensor);

        return dto;
    }

    public void deleteSensor(Long id){
        repository.deleteById(id);
    }

}