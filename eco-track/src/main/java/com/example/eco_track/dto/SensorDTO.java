package com.example.eco_track.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SensorDTO {

    private Long sensorID;
    private String location;
    private String type;
    private String status;
}