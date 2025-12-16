package com.example.orderprocesser.controller;

import com.example.orderprocesser.event.OrderCreatedEvent;
import com.example.orderprocesser.service.OrderProcessingService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/events")
@RequiredArgsConstructor
@Slf4j
public class EventController {

    private final OrderProcessingService orderProcessingService;

    @PostMapping("/order-created")
    public ResponseEntity<String> handleOrderCreated(@RequestBody OrderCreatedEvent event) {
        log.info("Received OrderCreatedEvent via HTTP for orderId: {}", event.getOrderId());
        
        try {
            orderProcessingService.processOrder(event);
            return ResponseEntity.ok("Event processed successfully");
        } catch (Exception e) {
            log.error("Error processing OrderCreatedEvent for orderId: {}", event.getOrderId(), e);
            return ResponseEntity.internalServerError().body("Error processing event: " + e.getMessage());
        }
    }
}