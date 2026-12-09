package com.luisrendonsanz.turnoflow.dto.workSchedule;

import com.luisrendonsanz.turnoflow.entity.Professional;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.DayOfWeek;
import java.time.LocalTime;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class WorkDtoResponse {
    private Long id;
    private Long professionalId;
    private DayOfWeek weekday;
    private LocalTime start;
    private LocalTime end;
}
