package com.example.eco_track.service.impl;

import com.example.eco_track.dto.AnalysisDTO;
import com.example.eco_track.entity.Analysis;
import com.example.eco_track.exception.ResourceNotFoundException;
import com.example.eco_track.repository.AnalysisRepository;
import com.example.eco_track.service.AnalysisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AnalysisServiceImpl implements AnalysisService {

    @Autowired
    private AnalysisRepository repository;

    public AnalysisDTO createAnalysis(AnalysisDTO dto){

        Analysis analysis = new Analysis();
        analysis.setDataID(dto.getDataID());
        analysis.setScientistID(dto.getScientistID());
        analysis.setFindings(dto.getFindings());
        analysis.setDate(dto.getDate());
        analysis.setStatus(dto.getStatus());

        Analysis saved = repository.save(analysis);

        dto.setAnalysisID(saved.getAnalysisID());
        return dto;
    }

    public List<AnalysisDTO> getAllAnalysis(){

        return repository.findAll()
                .stream()
                .map(a -> {
                    AnalysisDTO dto = new AnalysisDTO();
                    dto.setAnalysisID(a.getAnalysisID());
                    dto.setDataID(a.getDataID());
                    dto.setScientistID(a.getScientistID());
                    dto.setFindings(a.getFindings());
                    dto.setDate(a.getDate());
                    dto.setStatus(a.getStatus());
                    return dto;
                })
                .collect(Collectors.toList());
    }

    public AnalysisDTO getAnalysisById(Long id){

        Analysis a = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Analysis not found"));

        AnalysisDTO dto = new AnalysisDTO();
        dto.setAnalysisID(a.getAnalysisID());
        dto.setDataID(a.getDataID());
        dto.setScientistID(a.getScientistID());
        dto.setFindings(a.getFindings());
        dto.setDate(a.getDate());
        dto.setStatus(a.getStatus());

        return dto;
    }

    public AnalysisDTO updateAnalysis(Long id, AnalysisDTO dto){

        Analysis a = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Analysis not found"));

        a.setDataID(dto.getDataID());
        a.setScientistID(dto.getScientistID());
        a.setFindings(dto.getFindings());
        a.setDate(dto.getDate());
        a.setStatus(dto.getStatus());

        repository.save(a);

        return dto;
    }

    public void deleteAnalysis(Long id){
        repository.deleteById(id);
    }
}