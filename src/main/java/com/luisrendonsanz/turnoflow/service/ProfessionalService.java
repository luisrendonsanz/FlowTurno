package com.luisrendonsanz.turnoflow.service;

import com.luisrendonsanz.turnoflow.dto.professional.ProfessionalDtoRequest;
import com.luisrendonsanz.turnoflow.dto.professional.ProfessionalDtoResponse;
import com.luisrendonsanz.turnoflow.entity.Professional;
import com.luisrendonsanz.turnoflow.repository.ProfessionalRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProfessionalService {
    ProfessionalRepository professionalRepository;

    public ProfessionalService(ProfessionalRepository professionalRepository) {
        this.professionalRepository = professionalRepository;
    }

    public ProfessionalDtoResponse createProfessional(ProfessionalDtoRequest newProfessional) {
        Professional professional = professionalRepository.save(convertToEntity(newProfessional));
        return convertToResponse(professional);
    }
    public List<ProfessionalDtoResponse> getAllProfessionals() {
        List<ProfessionalDtoResponse> professionals = new ArrayList<>();
        for (Professional professional : professionalRepository.findAll()) {
            professionals.add(convertToResponse(professional));
        }
        return professionals;
    }

    private Professional convertToEntity(ProfessionalDtoRequest newProfessional) {
        Professional professional = new Professional();
        professional.setName(newProfessional.name());
        professional.setSpecialty(newProfessional.specialty());
        professional.setActive(newProfessional.active());
        return professional;
    }

    private ProfessionalDtoResponse convertToResponse(Professional professional) {
        return new ProfessionalDtoResponse(professional.getId(), professional.getName(), professional.getSpecialty(), professional.getActive());
    }
}
