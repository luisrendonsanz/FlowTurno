package com.luisrendonsanz.turnoflow.dto.appointment;

import com.luisrendonsanz.turnoflow.entity.Customer;
import com.luisrendonsanz.turnoflow.entity.Professional;
import com.luisrendonsanz.turnoflow.entity.Service;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.time.LocalTime;

public record AppointmentDtoRequest(

        @NotNull
        Customer customer,

        @NotNull
        Professional professional,

        @NotNull
        Service service,

        @NotBlank
        LocalDate date,

        @NotBlank
        LocalTime start,

        @NotBlank
        LocalTime end,

        @NotNull
        AppointmentState state

) {
}
