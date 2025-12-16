package com.example.orderapi.service;

import com.example.orderapi.event.OrderCreatedEvent;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

@Service
@RequiredArgsConstructor
@Slf4j
public class EventHttpClient {

    @Value("${app.order-processer.url:http://order-processer:8081}")
    private String orderProcesserUrl;

    private final ObjectMapper objectMapper = new ObjectMapper();
    private final HttpClient httpClient = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(10))
            .build();

    public void sendOrderCreatedEvent(OrderCreatedEvent event) {
        try {
            String jsonPayload = objectMapper.writeValueAsString(event);
            
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(orderProcesserUrl + "/events/order-created"))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(jsonPayload))
                    .timeout(Duration.ofSeconds(30))
                    .build();

            log.debug("Sending HTTP request to: {}", request.uri());
            
            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            
            if (response.statusCode() >= 200 && response.statusCode() < 300) {
                log.info("Successfully sent OrderCreatedEvent to order-processer for orderId: {}", event.getOrderId());
            } else {
                log.error("Failed to send OrderCreatedEvent to order-processer. Status: {}, Response: {}", 
                         response.statusCode(), response.body());
                throw new RuntimeException("HTTP request failed with status: " + response.statusCode());
            }
            
        } catch (Exception e) {
            log.error("Error sending OrderCreatedEvent to order-processer for orderId: {}", event.getOrderId(), e);
            throw new RuntimeException("Failed to send event via HTTP", e);
        }
    }
}