package com.luisrendonsanz.turnoflow.dto.services;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.Duration;


public record ServicesDtoRequest(


        @NotBlank
        String name,

        @NotBlank
        Duration duration,

        @NotNull
        @Positive
        BigDecimal precio,

        @NotNull
        Boolean active
) {

}
