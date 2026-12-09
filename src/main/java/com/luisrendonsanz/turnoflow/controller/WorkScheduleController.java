package com.luisrendonsanz.turnoflow.controller;

import com.luisrendonsanz.turnoflow.dto.workSchedule.WorkDtoRequest;
import com.luisrendonsanz.turnoflow.dto.workSchedule.WorkDtoResponse;
import com.luisrendonsanz.turnoflow.service.WorkService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/schedules")
public class WorkScheduleController {
    WorkService workService;
    public WorkScheduleController(WorkService workService) {
        this.workService = workService;
    }

    @PostMapping
    public WorkDtoResponse createWorkSchedule(@Valid @RequestBody WorkDtoRequest workSchedule) {
        return workService.createWorkSchedule(workSchedule);
    }

}
