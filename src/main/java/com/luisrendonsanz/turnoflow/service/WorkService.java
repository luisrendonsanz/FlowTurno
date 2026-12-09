package com.luisrendonsanz.turnoflow.service;

import com.luisrendonsanz.turnoflow.dto.workSchedule.WorkDtoRequest;
import com.luisrendonsanz.turnoflow.dto.workSchedule.WorkDtoResponse;
import com.luisrendonsanz.turnoflow.entity.Professional;
import com.luisrendonsanz.turnoflow.entity.WorkSchedule;
import com.luisrendonsanz.turnoflow.repository.ProfessionalRepository;
import com.luisrendonsanz.turnoflow.repository.WorkRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class WorkService {
    WorkRepository workRepository;
    ProfessionalRepository professionalRepository;
    public WorkService(WorkRepository workRepository,ProfessionalRepository professionalRepository) {
        this.workRepository = workRepository;
        this.professionalRepository = professionalRepository;
    }

    public WorkDtoResponse createWorkSchedule(WorkDtoRequest workSchedule) {
        Professional professional = findProfessionalOrThrow(workSchedule.professional());
        WorkSchedule work = workRepository.save(convertToEntity(workSchedule,professional));
        return convertToResponse(work);
    }
    private Professional findProfessionalOrThrow(Long professionalId) {
        return professionalRepository.findById(professionalId).orElseThrow
                (
                        () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "professional no existe")
                );
    }


    private WorkSchedule convertToEntity(WorkDtoRequest workSchedule,Professional professional) {
        WorkSchedule entity = new WorkSchedule();
        entity.setWeekday(workSchedule.weekday());
        entity.setProfessional(professional);
        entity.setStart(workSchedule.start());
        entity.setEnd(workSchedule.end());
        return entity;
    }
    private WorkDtoResponse convertToResponse (WorkSchedule entity) {
        return new WorkDtoResponse(entity.getId(),entity.getProfessional().getId(),entity.getWeekday(),entity.getStart(),entity.getEnd());
    }
}
