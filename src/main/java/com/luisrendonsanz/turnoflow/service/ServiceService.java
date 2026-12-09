package com.luisrendonsanz.turnoflow.service;


import com.luisrendonsanz.turnoflow.dto.services.ServicesDtoRequest;
import com.luisrendonsanz.turnoflow.dto.services.ServicesDtoResponse;

import com.luisrendonsanz.turnoflow.repository.ServiceRepository;
import com.luisrendonsanz.turnoflow.entity.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@org.springframework.stereotype.Service
public class ServiceService {
    ServiceRepository serviceRepository;
    public ServiceService(ServiceRepository serviceRepository) {
        this.serviceRepository = serviceRepository;
    }

    public ServicesDtoResponse createServices(ServicesDtoRequest servicesDtoRequest) {
        Service service = serviceRepository.save(convertToEntity(servicesDtoRequest));
        return convertToResponse(service);
    }

    public ServicesDtoResponse getServices(Long id) {
        Service service = serviceRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        return convertToResponse(service);
    }



    private Service convertToEntity(ServicesDtoRequest newServices) {
        Service service = new Service();
        service.setName(newServices.name());
        service.setDuration(newServices.duration());
        service.setPrecio(newServices.precio());
        service.setActive(newServices.active());
        return service;
    }

    private ServicesDtoResponse convertToResponse(Service service) {
        return new ServicesDtoResponse(service.getId(), service.getName(), service.getDuration(), service.getPrecio(), service.getActive());
    }
}
