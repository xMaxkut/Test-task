package com.example.auth_api.process.repository;

import com.example.auth_api.process.entity.ProcessLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ProcessLogRepository extends JpaRepository<ProcessLog, UUID> {

}
