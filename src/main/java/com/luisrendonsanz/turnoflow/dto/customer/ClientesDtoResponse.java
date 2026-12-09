package com.luisrendonsanz.turnoflow.dto.customer;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class ClientesDtoResponse {
    private Long id;
    private String name;
    private String email;
    private String phone;

}
