package com.luisrendonsanz.turnoflow.entity;

import com.luisrendonsanz.turnoflow.dto.appointment.AppointmentState;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;


@Entity
@Table(name = "citas")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class Appointment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    private Long id;

    @ManyToOne()
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @ManyToOne()
    @JoinColumn(name = "professional_id", nullable = false)
    private Professional professional;

    @ManyToOne()
    @JoinColumn(name = "service_id", nullable = false)
    private Service service;

    @NotNull
    private LocalDate date;

    @Column(name = "end_time", nullable = false)
    @NotNull
    private LocalTime end;

    @Column(name = "start_time", nullable = false)
    @NotNull
    private LocalTime start;

    @Enumerated(EnumType.STRING)
    private AppointmentState state;


}
