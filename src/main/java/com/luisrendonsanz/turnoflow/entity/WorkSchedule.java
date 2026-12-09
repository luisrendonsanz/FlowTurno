package com.luisrendonsanz.turnoflow.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.DayOfWeek;
import java.time.LocalTime;

@Entity
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class WorkSchedule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    private Long id;

    @ManyToOne()
    @JoinColumn(name = "professional_id", nullable = false)
    private Professional professional;

    @NotBlank
    private DayOfWeek weekday;

    @Column(name = "start_time", nullable = false)
    @NotNull
    private LocalTime start;

    @Column(name = "end_time", nullable = false)
    @NotNull
    private LocalTime end;

}
