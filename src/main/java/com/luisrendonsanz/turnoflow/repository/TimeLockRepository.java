package com.luisrendonsanz.turnoflow.repository;

import com.luisrendonsanz.turnoflow.entity.TimeLock;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TimeLockRepository extends JpaRepository<TimeLock, Long> {
}
