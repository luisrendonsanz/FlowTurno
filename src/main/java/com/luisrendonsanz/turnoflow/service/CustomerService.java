package com.luisrendonsanz.turnoflow.service;

import com.luisrendonsanz.turnoflow.dto.customer.ClientesDtoRequest;
import com.luisrendonsanz.turnoflow.dto.customer.ClientesDtoResponse;

import com.luisrendonsanz.turnoflow.entity.Customer;

import com.luisrendonsanz.turnoflow.repository.CustomerRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
public class CustomerService {
    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public List<ClientesDtoResponse> listarClientes() {
        List<ClientesDtoResponse> clientesDtoResponses = new ArrayList<>();
        for (Customer customer : customerRepository.findAll()) {
            clientesDtoResponses.add(convertToResponse(customer));
        }
        return clientesDtoResponses;
    }

    public ClientesDtoResponse getById(Long id) {
        Customer customer = customerRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        return convertToResponse(customer);
    }

    public ClientesDtoResponse createCustomer(ClientesDtoRequest newCustomer) {
        return convertToResponse(customerRepository.save(convertToEntity(newCustomer)));
    }


    private Customer convertToEntity(ClientesDtoRequest newCustomer) {
        Customer customer = new Customer();
        customer.setName(newCustomer.name());
        customer.setEmail(newCustomer.email());
        customer.setPhone(newCustomer.phone());
        return customer;
    }

    private ClientesDtoResponse convertToResponse(Customer customer) {
        return new ClientesDtoResponse(customer.getId(), customer.getName(), customer.getEmail(), customer.getPhone());
    }


}
