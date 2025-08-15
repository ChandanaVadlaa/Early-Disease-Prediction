
package com.example.edps.dto;

public class PredictResponse {
    public double probability;
    public String label;
    public String model;
    public long predictionId;

    public PredictResponse(double probability, String label, String model, long predictionId) {
        this.probability = probability;
        this.label = label;
        this.model = model;
        this.predictionId = predictionId;
    }
}
