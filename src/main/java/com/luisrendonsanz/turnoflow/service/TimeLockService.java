package com.luisrendonsanz.turnoflow.service;

import com.luisrendonsanz.turnoflow.dto.timeLock.TimeLockRequest;
import com.luisrendonsanz.turnoflow.dto.timeLock.TimeLockResponse;
import com.luisrendonsanz.turnoflow.entity.Professional;
import com.luisrendonsanz.turnoflow.entity.TimeLock;
import com.luisrendonsanz.turnoflow.repository.ProfessionalRepository;
import com.luisrendonsanz.turnoflow.repository.TimeLockRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class TimeLockService {
    final private TimeLockRepository timeLockRepository;
    final private ProfessionalRepository professionalRepository;

    public TimeLockService(TimeLockRepository timeLockRepository, ProfessionalRepository professionalRepository) {
        this.timeLockRepository = timeLockRepository;
        this.professionalRepository = professionalRepository;
    }


    public TimeLockResponse createTimeLock(TimeLockRequest timeLockRequest) {
        Professional professional =  findProfessionalOrThrow(timeLockRequest.professionalId());
        TimeLock timeLock = convertToEntity(timeLockRequest, professional);
        TimeLock entity = timeLockRepository.save(timeLock);
        return convertToResponse(entity);
    }

    private Professional findProfessionalOrThrow(Long professionalId) {
        return professionalRepository.findById(professionalId).orElseThrow
                (
                        () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "professional no existe")
                );
    }

    private TimeLock convertToEntity(TimeLockRequest timeLockRequest, Professional professional) {
        TimeLock timeLock = new TimeLock();
        timeLock.setReason(timeLockRequest.reason());
        timeLock.setProfessional(professional);
        timeLock.setStart(timeLockRequest.start());
        timeLock.setEnd(timeLockRequest.end());
        return timeLock;
    }

    private TimeLockResponse convertToResponse(TimeLock timeLock) {
        return new TimeLockResponse(timeLock.getId(), timeLock.getProfessional().getId(), timeLock.getProfessional().getName(), timeLock.getStart(), timeLock.getEnd(), timeLock.getReason());
    }

}
