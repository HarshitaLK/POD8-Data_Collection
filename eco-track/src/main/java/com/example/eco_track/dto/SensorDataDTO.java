package com.example.eco_track.dto;

import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
@Setter
public class SensorDataDTO {

    private Long dataID;
    private Long sensorID;
    private String parametersJSON;
    private LocalDateTime timestamp;
}