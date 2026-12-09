package com.luisrendonsanz.turnoflow.service;

import com.luisrendonsanz.turnoflow.dto.appointment.AppointmentDtoRequest;
import com.luisrendonsanz.turnoflow.dto.appointment.AppointmentDtoResponse;
import com.luisrendonsanz.turnoflow.entity.Appointment;
import com.luisrendonsanz.turnoflow.entity.Customer;
import com.luisrendonsanz.turnoflow.entity.Professional;
import com.luisrendonsanz.turnoflow.repository.AppointmentRepository;
import com.luisrendonsanz.turnoflow.entity.Service;
import com.luisrendonsanz.turnoflow.repository.CustomerRepository;
import com.luisrendonsanz.turnoflow.repository.ProfessionalRepository;
import com.luisrendonsanz.turnoflow.repository.ServiceRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@org.springframework.stereotype.Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final CustomerRepository customerRepository;
    private final ProfessionalRepository professionalRepository;
    private final ServiceRepository serviceRepository;

    public AppointmentService(AppointmentRepository appointmentRepository, CustomerRepository customerRepository, ProfessionalRepository professionalRepository, ServiceRepository serviceRepository) {
        this.appointmentRepository = appointmentRepository;
        this.customerRepository = customerRepository;
        this.professionalRepository = professionalRepository;
        this.serviceRepository = serviceRepository;
    }

    public AppointmentDtoResponse createAppointment(AppointmentDtoRequest appointmentDtoRequest) {
        Customer customer = findCustomerOrThrow(appointmentDtoRequest.customer().getId());
        Professional professional =  findProfessionalOrThrow(appointmentDtoRequest.professional().getId());
        Service service = findServiceOrThrow(appointmentDtoRequest.service().getId());
        Appointment appointment = convertToEntity(appointmentDtoRequest,customer, professional, service);
        appointmentRepository.save(appointment);
        return convertToResponse(appointment);
    }
    public AppointmentDtoResponse findById (Long id) {
        Appointment appointment = appointmentRepository.findById(id).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND));
        return convertToResponse(appointment);
    }

    private Customer findCustomerOrThrow(Long customerId) {
        return customerRepository.findById(customerId).orElseThrow
                (
                        () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer no existe")
                );
    }
    private Professional findProfessionalOrThrow(Long professionalId) {
        return professionalRepository.findById(professionalId).orElseThrow
                (
                        () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "professional no existe")
                );
    }
    private Service findServiceOrThrow(Long serviceId) {
        return serviceRepository.findById(serviceId).orElseThrow
                (
                        () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "professional no existe")
                );
    }

    private AppointmentDtoResponse convertToResponse(Appointment appointment) {
        return new AppointmentDtoResponse(
                appointment.getId(),appointment.getCustomer().getId(),appointment.getCustomer().getName(),
                appointment.getProfessional().getId(),appointment.getProfessional().getName(),
                appointment.getService().getId(),appointment.getService().getName(),appointment.getDate(),appointment.getStart(),
                appointment.getEnd(),
                appointment.getState()
        );
    }


    private Appointment convertToEntity(AppointmentDtoRequest appointmentDtoRequest,Customer customer, Professional professional, Service service) {
        Appointment appointment = new Appointment();
        appointment.setCustomer(customer);
        appointment.setProfessional(professional);
        appointment.setService(service);
        appointment.setDate(appointmentDtoRequest.date());
        appointment.setStart(appointmentDtoRequest.start());
        appointment.setEnd(appointmentDtoRequest.end());
        appointment.setState(appointmentDtoRequest.state());
        return appointment;
    }




}
