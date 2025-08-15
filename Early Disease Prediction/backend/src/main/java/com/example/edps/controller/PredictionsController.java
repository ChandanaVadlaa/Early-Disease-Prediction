
package com.example.edps.controller;

import com.example.edps.entity.Prediction;
import com.example.edps.repo.PredictionRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/predictions")
public class PredictionsController {
    private final PredictionRepository repo;
    public PredictionsController(PredictionRepository repo){ this.repo = repo; }

    @GetMapping
    public List<Prediction> list(@RequestParam(required=false) Long patientId){
        if (patientId != null) return repo.findByPatientId(patientId);
        return repo.findAll();
    }
}
