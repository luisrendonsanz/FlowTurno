package com.luisrendonsanz.turnoflow.repository;

import com.luisrendonsanz.turnoflow.entity.WorkSchedule;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WorkRepository extends JpaRepository<WorkSchedule,Long> {

}
