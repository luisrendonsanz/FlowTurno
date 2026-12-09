package com.luisrendonsanz.turnoflow.controller;

import com.luisrendonsanz.turnoflow.dto.customer.ClientesDtoRequest;
import com.luisrendonsanz.turnoflow.dto.customer.ClientesDtoResponse;
import com.luisrendonsanz.turnoflow.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class CustomerController {
    CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }


    @GetMapping("clientes")
    public ResponseEntity<List<ClientesDtoResponse>> listarClientes() {
        return ResponseEntity.ok(customerService.listarClientes());
    }
    @GetMapping("clientes/{id}")
    public ResponseEntity<ClientesDtoResponse> getById (@Valid @PathVariable Long id) {
        return ResponseEntity.ok().body(customerService.getById(id));
    }

    @PostMapping("clientes")
    public ResponseEntity<ClientesDtoResponse> createCustomer (@Valid @RequestBody ClientesDtoRequest newCustomer){
        return ResponseEntity.status(201).body(customerService.createCustomer(newCustomer));
    }

}
