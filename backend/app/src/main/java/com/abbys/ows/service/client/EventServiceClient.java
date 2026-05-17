package com.abbys.ows.service.client;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Component
@RequiredArgsConstructor
@Slf4j
public class EventServiceClient {
    private final RestTemplate restTemplate;

    public void scheduleExpiration(Long orderId, int timeoutSeconds) {
        String url = "http://localhost:8081/schedule-expiration";

        Map<String, Object> payload = Map.of(
                "orderId", orderId,
                "timeoutSeconds", timeoutSeconds
        );

        try {
            ResponseEntity<String> response = restTemplate.postForEntity(
                    url,
                    payload,
                    String.class
            );

            log.info(
                    "Expiration scheduled for order {}. Response: {}",
                    orderId,
                    response.getStatusCode()
            );
        } catch (Exception e) {
            log.error(
                    "Failed to schedule expiration for order {}",
                    orderId,
                    e
            );
        }
    }
}
