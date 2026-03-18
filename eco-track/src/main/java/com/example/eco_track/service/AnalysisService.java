package com.example.eco_track.service;

import com.example.eco_track.dto.AnalysisDTO;

import java.util.List;

public interface AnalysisService {

    AnalysisDTO createAnalysis(AnalysisDTO dto);

    List<AnalysisDTO> getAllAnalysis();

    AnalysisDTO getAnalysisById(Long id);

    AnalysisDTO updateAnalysis(Long id, AnalysisDTO dto);

    void deleteAnalysis(Long id);
}