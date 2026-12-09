package com.luisrendonsanz.turnoflow.controller;

import com.luisrendonsanz.turnoflow.dto.services.ServicesDtoRequest;
import com.luisrendonsanz.turnoflow.dto.services.ServicesDtoResponse;
import com.luisrendonsanz.turnoflow.service.ServiceService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/services")
public class ServicesController {

    ServiceService serviceService;

    public ServicesController(ServiceService serviceService) {
        this.serviceService = serviceService;
    }

    @PostMapping
    public ServicesDtoResponse createService( @Valid @RequestBody ServicesDtoRequest servicesDtoRequest) {
        return serviceService.createServices(servicesDtoRequest);
    }
}
