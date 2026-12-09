package com.luisrendonsanz.turnoflow.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "bloqueo_horario")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TimeLock {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    private Long id;

    @ManyToOne()
    @JoinColumn(name = "professional_id", nullable = false)
    private Professional professional;

    @Column(name = "start_time", nullable = false)
    @NotNull
    private LocalDateTime start;

    @Column(name = "end_time", nullable = false)
    @NotNull
    private LocalDateTime end;

    @NotBlank
    private String reason;

}
