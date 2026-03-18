package com.example.eco_track.dto;

import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;

@Getter
@Setter
public class AnalysisDTO {

    private Long analysisID;
    private Long dataID;
    private Long scientistID;
    private String findings;
    private LocalDate date;
    private String status;
}