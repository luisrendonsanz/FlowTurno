package com.luisrendonsanz.turnoflow.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import com.luisrendonsanz.turnoflow.entity.Service;

public interface ServiceRepository extends JpaRepository<Service,Long> {

}
