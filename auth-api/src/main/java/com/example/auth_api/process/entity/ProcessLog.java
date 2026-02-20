package com.example.auth_api.process.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Table(name = "processing_log")
@Entity
@Data
public class ProcessLog {
    @Id
    @Column(name = "id")
    @GeneratedValue
    UUID id;

    @Column(name = "user_id")
    UUID userId;

    @Column(name = "input_text")
    String inputText;

    @Column(name = "output_text")
    String outputText;

    @Column(name = "created_at")
    LocalDateTime createdAt;

    public ProcessLog() { }

    public ProcessLog(UUID userId, String inputText, String outputText, LocalDateTime createdAt) {
        this.userId = userId;
        this.inputText = inputText;
        this.outputText = outputText;
        this.createdAt = createdAt;
    }
}
