package com.luisrendonsanz.turnoflow.dto.timeLock;

import com.luisrendonsanz.turnoflow.entity.Professional;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record TimeLockRequest(

        @NotNull
        Long professionalId,

        @NotBlank
        LocalDateTime start,

        @NotBlank
        LocalDateTime end,

        @NotBlank String reason
) {
}
