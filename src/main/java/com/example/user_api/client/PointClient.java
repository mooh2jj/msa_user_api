package com.example.user_api.client;

import com.example.user_api.dto.AddPointRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Slf4j
@Component
public class PointClient {

    private final RestClient restClient;

    public PointClient(
            @Value("${client.point-service.url}") String pointServiceUrl
    ) {
        this.restClient = RestClient.builder()
                .baseUrl(pointServiceUrl)
                .build();
    }

    public void addPoint(Long userId, int amount) {
        log.info("Adding points: userId={}, amount={}", userId, amount);
        this.restClient.post()
                .uri("/api/points/add")
                .contentType(MediaType.APPLICATION_JSON)
                .body(AddPointRequest.of(userId, amount))
                .retrieve()
                .toBodilessEntity();
    }

}
