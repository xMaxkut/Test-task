package com.example.auth_api.process.service;

import com.example.auth_api.auth.dto.LoginRequest;
import com.example.auth_api.data.DataApiResponse;
import com.example.auth_api.process.dto.ProcessResponse;
import com.example.auth_api.process.entity.ProcessLog;
import com.example.auth_api.process.repository.ProcessLogRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class ProcessService {
    private final ProcessLogRepository processLogRepository;
    private final RestClient restClient;
    public ProcessService(
            ProcessLogRepository processLogRepository,
            RestClient restClient) {
        this.processLogRepository = processLogRepository;
        this.restClient = restClient;
    }

    public ProcessResponse process(String text, UUID userId) {
        DataApiResponse response = restClient.post()
                .uri("http://data-api:8081/api/process")
                .header("X-Internal-Token", "my-secret-token")
                .body(new LoginRequest(text))
                .retrieve()
                .body(DataApiResponse.class);

        if (response == null)
            throw new RuntimeException("data-api returned empty response");

        processLogRepository.save(new ProcessLog(userId, text, response.result(), LocalDateTime.now()));
        return new ProcessResponse(text, response.result());
    }
}
