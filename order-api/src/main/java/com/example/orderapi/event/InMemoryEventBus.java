package com.example.orderapi.event;

import com.example.orderapi.service.EventHttpClient;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Component
@RequiredArgsConstructor
@Slf4j
public class InMemoryEventBus implements EventBus {

    private final EventHttpClient eventHttpClient;
    private final Map<Class<?>, List<EventHandler<?>>> subscribers = new ConcurrentHashMap<>();
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    @Override
    public <T> void publish(T event) {
        Class<?> eventType = event.getClass();
        List<EventHandler<?>> handlers = subscribers.getOrDefault(eventType, List.of());
        
        log.debug("Publishing event: {} to {} handler(s)", eventType.getSimpleName(), handlers.size());
        
        // Handle HTTP publishing for OrderCreatedEvent
        if (event instanceof OrderCreatedEvent orderCreatedEvent) {
            try {
                log.debug("Sending OrderCreatedEvent via HTTP for orderId: {}", orderCreatedEvent.getOrderId());
                eventHttpClient.sendOrderCreatedEvent(orderCreatedEvent);
                log.debug("Successfully sent OrderCreatedEvent via HTTP for orderId: {}", orderCreatedEvent.getOrderId());
            } catch (Exception ex) {
                log.error("Failed to send OrderCreatedEvent via HTTP for orderId: {}. Error: {}", 
                        orderCreatedEvent.getOrderId(), ex.getMessage(), ex);
                throw new RuntimeException("Failed to publish event via HTTP", ex);
            }
        }
        
        if (handlers.isEmpty()) {
            log.warn("No handlers registered for event type: {}", eventType.getSimpleName());
        }

        for (EventHandler<?> handler : handlers) {
            executor.submit(() -> {
                try {
                    log.debug("Dispatching {} to handler", eventType.getSimpleName());
                    @SuppressWarnings("unchecked")
                    EventHandler<Object> typedHandler = (EventHandler<Object>) handler;
                    typedHandler.handle(event);
                    log.debug("Handler completed processing {}", eventType.getSimpleName());
                } catch (Exception ex) {
                    log.error("Failed to handle event {}. Error: {}", eventType.getSimpleName(), ex.getMessage(), ex);
                }
            });
        }
    }

    @Override
    public <T> void subscribe(Class<T> eventType, EventHandler<T> listener) {
        subscribers
                .computeIfAbsent(eventType, k -> new CopyOnWriteArrayList<>())
                .add(listener);

        int handlerCount = subscribers.get(eventType).size();
        log.info("Subscribed handler to event: {}. Total handlers for this event: {}",
                eventType.getSimpleName(), handlerCount);
    }
}
