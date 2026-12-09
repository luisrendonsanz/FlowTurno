package com.luisrendonsanz.turnoflow.dto.professional;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ProfessionalDtoRequest(


        @NotBlank
        String name,

        @NotBlank
        String specialty,

        @NotNull
        Boolean active
) {

}
