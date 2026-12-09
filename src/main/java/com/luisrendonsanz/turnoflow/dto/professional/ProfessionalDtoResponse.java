package com.luisrendonsanz.turnoflow.dto.professional;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter

public class ProfessionalDtoResponse {
    private Long id;
    private String name;
    private String specialty;
    private Boolean active;
}
