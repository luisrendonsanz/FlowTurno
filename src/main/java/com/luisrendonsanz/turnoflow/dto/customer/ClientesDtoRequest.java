package com.luisrendonsanz.turnoflow.dto.customer;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;



public record ClientesDtoRequest(

        @NotBlank
        String name,

        @NotBlank
        String email,

        @Size(min = 10, max =15)
        String phone


) {

}



