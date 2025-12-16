package com.example.orderprocesser.service;

import com.example.orderprocesser.domain.ProcessedEvent;
import com.example.orderprocesser.event.OrderCreatedEvent;
import com.example.orderprocesser.repository.ProcessedEventRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderProcessingService {

    private final ProcessedEventRepository processedEventRepository;

    public void processOrder(OrderCreatedEvent event) {
        log.info("Received OrderCreatedEvent for orderId: {}, customerId: {}, totalAmount: {}, items count: {}",
                event.getOrderId(), event.getCustomerId(), event.getTotalAmount(), event.getPayload().size());
        
        if (processedEventRepository.existsById(event.getOrderId())) {
            log.warn("Duplicate event detected - Order {} already processed. Skipping.", event.getOrderId());
            return;
        }

        log.debug("Processing order {} - items: {}", event.getOrderId(), event.getPayload());
        
        processedEventRepository.save(
                ProcessedEvent.builder().eventId(event.getOrderId()).processedAt(Instant.now()).build()
        );

        log.info("Order {} processed successfully and marked as completed", event.getOrderId());
    }
}
