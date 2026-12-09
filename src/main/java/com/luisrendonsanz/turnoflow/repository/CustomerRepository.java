package com.luisrendonsanz.turnoflow.repository;

import com.luisrendonsanz.turnoflow.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

public interface CustomerRepository extends JpaRepository<Customer,Long> {
}
