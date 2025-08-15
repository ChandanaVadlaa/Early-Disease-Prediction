
package com.example.edps.dto;

import jakarta.validation.constraints.*;

public class PatientCreateRequest {
    @NotBlank public String name;
    @Positive public int age;
    @NotBlank public String gender;
    public PatientCreateRequest() {}
}
