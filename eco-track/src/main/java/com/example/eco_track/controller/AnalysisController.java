package com.example.eco_track.controller;

import com.example.eco_track.dto.AnalysisDTO;
import com.example.eco_track.service.AnalysisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/analysis")
public class AnalysisController {

    @Autowired
    private AnalysisService service;

    @PostMapping
    public AnalysisDTO create(@RequestBody AnalysisDTO dto){
        return service.createAnalysis(dto);
    }

    @GetMapping
    public List<AnalysisDTO> getAll(){
        return service.getAllAnalysis();
    }

    @GetMapping("/{id}")
    public AnalysisDTO getById(@PathVariable Long id){
        return service.getAnalysisById(id);
    }

    @PutMapping("/{id}")
    public AnalysisDTO update(@PathVariable Long id,@RequestBody AnalysisDTO dto){
        return service.updateAnalysis(id,dto);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id){
        service.deleteAnalysis(id);
        return "Analysis deleted";
    }
}