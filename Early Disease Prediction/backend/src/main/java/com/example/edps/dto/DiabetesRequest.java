
package com.example.edps.dto;

import jakarta.validation.constraints.*;

public class DiabetesRequest {
    @Min(0) public int pregnancies;
    @Positive public double glucose;
    @Positive public double bloodPressure;
    @Positive public double skinThickness;
    @Positive public double insulin;
    @Positive public double bmi;
    @Positive public double diabetesPedigreeFunction;
    @Positive public int age;

    public DiabetesRequest() {}
}
