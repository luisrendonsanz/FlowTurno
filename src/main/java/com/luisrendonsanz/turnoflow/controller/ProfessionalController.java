package com.luisrendonsanz.turnoflow.controller;


import com.luisrendonsanz.turnoflow.dto.professional.ProfessionalDtoRequest;
import com.luisrendonsanz.turnoflow.dto.professional.ProfessionalDtoResponse;
import com.luisrendonsanz.turnoflow.service.ProfessionalService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/professional")
public class ProfessionalController {
    ProfessionalService  professionalService;

    public ProfessionalController(ProfessionalService professionalService) {
        this.professionalService = professionalService;
    }

    @PostMapping
    public ResponseEntity<ProfessionalDtoResponse> createCustomer(@Valid @RequestBody ProfessionalDtoRequest newProfessional) {
        return ResponseEntity.status(201).body(professionalService.createProfessional(newProfessional));
    }

    @GetMapping
    public ResponseEntity<List<ProfessionalDtoResponse>> getAllProfessionals() {
        return ResponseEntity.ok().body(professionalService.getAllProfessionals());
    }
}
