
package com.example.edps.controller;

import com.example.edps.dto.DiabetesRequest;
import com.example.edps.dto.HeartRequest;
import com.example.edps.dto.PredictResponse;
import com.example.edps.entity.Prediction;
import com.example.edps.service.ModelService;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/predict")
public class ModelController {

    private final ModelService modelService;
    public ModelController(ModelService modelService){ this.modelService = modelService; }

    @PostMapping(value="/diabetes", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public PredictResponse predictDiabetes(@Valid @RequestBody DiabetesRequest req,
                                           @RequestParam(required = false) Long patientId) {
        double prob = modelService.predictDiabetes(req);
        Prediction saved = modelService.savePrediction(patientId, "diabetes", prob, req);
        String label = prob >= 0.5 ? "HIGH_RISK" : "LOW_RISK";
        return new PredictResponse(prob, label, "diabetes", saved.getId());
    }

    @PostMapping(value="/heart", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public PredictResponse predictHeart(@Valid @RequestBody HeartRequest req,
                                        @RequestParam(required = false) Long patientId) {
        double prob = modelService.predictHeart(req);
        Prediction saved = modelService.savePrediction(patientId, "heart", prob, req);
        String label = prob >= 0.5 ? "HIGH_RISK" : "LOW_RISK";
        return new PredictResponse(prob, label, "heart", saved.getId());
    }
}
