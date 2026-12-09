package com.luisrendonsanz.turnoflow.dto.workSchedule;

import com.luisrendonsanz.turnoflow.entity.Professional;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.DayOfWeek;
import java.time.LocalTime;

public record WorkDtoRequest(

        @NotNull
        Long professional,

        @NotBlank
        DayOfWeek weekday,

        @NotBlank
        LocalTime start,

        @NotBlank
        LocalTime end

) {
}
