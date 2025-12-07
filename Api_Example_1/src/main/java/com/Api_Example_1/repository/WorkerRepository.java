package com.Api_Example_1.repository;

import com.Api_Example_1.entity.Worker;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WorkerRepository extends JpaRepository <Worker, Long> {
}
