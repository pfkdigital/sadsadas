package com.example.orderprocesser.consumer;

import com.example.orderprocesser.event.EventBus;
import com.example.orderprocesser.event.OrderCreatedEvent;
import com.example.orderprocesser.service.OrderProcessingService;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class OrderCreatedEventConsumer {
    private final OrderProcessingService orderProcessingService;
    private final EventBus eventBus;

    @PostConstruct
    void subscribe() {
        log.info("Initializing OrderCreatedEventConsumer - subscribing to OrderCreatedEvent");
        eventBus.subscribe(
                OrderCreatedEvent.class,
                orderProcessingService::processOrder
        );
        log.info("OrderCreatedEventConsumer successfully subscribed to OrderCreatedEvent");
    }
}
