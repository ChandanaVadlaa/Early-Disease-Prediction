
package com.example.edps.controller;

import com.example.edps.dto.PatientCreateRequest;
import com.example.edps.entity.Patient;
import com.example.edps.repo.PatientRepository;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patients")
public class PatientsController {

    private final PatientRepository repo;
    public PatientsController(PatientRepository repo){ this.repo = repo; }

    @PostMapping
    public Patient create(@Valid @RequestBody PatientCreateRequest req){
        Patient p = new Patient();
        p.setName(req.name);
        p.setAge(req.age);
        p.setGender(req.gender);
        return repo.save(p);
    }

    @GetMapping
    public List<Patient> list(){
        return repo.findAll();
    }
}
