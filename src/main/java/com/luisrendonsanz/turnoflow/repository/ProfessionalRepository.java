package com.luisrendonsanz.turnoflow.repository;

import com.luisrendonsanz.turnoflow.entity.Professional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

public interface ProfessionalRepository extends JpaRepository<Professional,Long> {
}
