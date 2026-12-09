package com.luisrendonsanz.turnoflow.dto.appointment;

import com.luisrendonsanz.turnoflow.entity.Customer;
import com.luisrendonsanz.turnoflow.entity.Professional;
import com.luisrendonsanz.turnoflow.entity.Service;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@AllArgsConstructor
public class AppointmentDtoResponse {

    Long id;

    private Long customerId;

    private String customerName;

    private Long professionalId;

    private String nameProfessional;

    private Long serviceId;

    private String nameService;


    private LocalDate date;


    private LocalTime start;


    private LocalTime end;


    private AppointmentState state;

}
