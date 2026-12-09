package com.luisrendonsanz.turnoflow.dto.services;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Duration;

@Setter
@Getter
@AllArgsConstructor
public class ServicesDtoResponse {
    private Long id;
    private String name;
    private Duration duration;
    private BigDecimal precio;
    private Boolean active;
}
