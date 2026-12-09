package com.luisrendonsanz.turnoflow.dto.timeLock;

import com.luisrendonsanz.turnoflow.entity.Professional;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TimeLockResponse {
    private Long id;
    private Long professionalId;
    private String professionalName;
    private LocalDateTime start;
    private LocalDateTime end;
    private String reason;
}
