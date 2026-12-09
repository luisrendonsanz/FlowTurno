package com.luisrendonsanz.turnoflow.controller;

import com.luisrendonsanz.turnoflow.dto.appointment.AppointmentDtoRequest;
import com.luisrendonsanz.turnoflow.dto.appointment.AppointmentDtoResponse;
import com.luisrendonsanz.turnoflow.dto.professional.ProfessionalDtoResponse;
import com.luisrendonsanz.turnoflow.service.AppointmentService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/appointment")
public class AppointmentController {
    AppointmentService appointmentService;

    AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    @PostMapping
    public ResponseEntity<AppointmentDtoResponse> createAppointment(@Valid @RequestBody AppointmentDtoRequest request) {
        return ResponseEntity.ok().body(appointmentService.createAppointment(request));
    }

    @GetMapping("{id}")
    public ResponseEntity<AppointmentDtoResponse> getAppointmentById(@Valid @PathVariable Long id) {
        return ResponseEntity.ok().body(appointmentService.findById(id));
    }


}
