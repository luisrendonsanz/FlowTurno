package com.luisrendonsanz.turnoflow.controller;

import com.luisrendonsanz.turnoflow.dto.timeLock.TimeLockRequest;
import com.luisrendonsanz.turnoflow.dto.timeLock.TimeLockResponse;
import com.luisrendonsanz.turnoflow.service.TimeLockService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/timelock")
public class TimeLockController {
    TimeLockService timeLockService;

    public TimeLockController(TimeLockService timeLockService) {
        this.timeLockService = timeLockService;

    }
    @PostMapping
    public TimeLockResponse createTimeLock(@Valid @RequestBody TimeLockRequest timeLockRequest) {
        return timeLockService.createTimeLock(timeLockRequest);
    }
}
