
package com.example.edps.dto;

import jakarta.validation.constraints.*;

public class HeartRequest {
    @Positive public int age;
    @Min(0) @Max(1) public int sex;
    @Min(0) @Max(3) public int cp;
    @Positive public int trestbps;
    @Positive public int chol;
    @Min(0) @Max(1) public int fbs;
    @Min(0) @Max(2) public int restecg;
    @Positive public int thalach;
    @Min(0) @Max(1) public int exang;
    @DecimalMin("0.0") public double oldpeak;
    @Min(0) @Max(2) public int slope;
    @Min(0) @Max(3) public int ca;
    @Min(0) @Max(3) public int thal;
    public HeartRequest() {}
}
