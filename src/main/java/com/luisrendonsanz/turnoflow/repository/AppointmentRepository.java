package com.luisrendonsanz.turnoflow.repository;

import com.luisrendonsanz.turnoflow.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<Appointment,Long> {

}
