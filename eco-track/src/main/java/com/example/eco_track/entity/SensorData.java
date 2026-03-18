package com.example.eco_track.entity;
import jakarta.persistence.*;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class SensorData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long dataID;

    private Long sensorID;

    @Column(columnDefinition = "TEXT")
    private String parametersJSON;

    private LocalDateTime timestamp;
}