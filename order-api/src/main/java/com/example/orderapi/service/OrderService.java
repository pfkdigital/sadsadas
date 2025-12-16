package com.example.orderapi.service;

import com.example.orderapi.domain.Order;
import com.example.orderapi.domain.OrderItem;
import com.example.orderapi.domain.OrderStatus;
import com.example.orderapi.dto.CreateOrderRequestDto;
import com.example.orderapi.dto.CreateOrderResponseDto;
import com.example.orderapi.error.EventPublisherException;
import com.example.orderapi.event.OrderCreatedEvent;
import com.example.orderapi.event.OrderItemPayload;
import com.example.orderapi.event.EventBus;
import com.example.orderapi.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {

    private final OrderRepository orderRepository;
    private final EventBus eventBus;

    public CreateOrderResponseDto createOrder(CreateOrderRequestDto requestDto) {
        log.debug("Creating order for customerId: {} with {} items",
                requestDto.getCustomerId(), requestDto.getOrderItems().size());
        
        Order order = Order
                .builder()
                .customerId(requestDto.getCustomerId())
                .totalAmount(requestDto.getTotalAmount())
                .build();

        requestDto.getOrderItems().stream().map(item ->
                OrderItem
                        .builder()
                        .productName(item.getProductName())
                        .quantity(item.getQuantity())
                        .unitPrice(item.getUnitPrice())
                        .order(order)
                        .build()
        ).forEach(order::addOrderItem);

        var savedOrder = orderRepository.save(order);
        log.info("Order persisted to database with orderId: {}, customerId: {}, totalAmount: {}",
                savedOrder.getId(), savedOrder.getCustomerId(), savedOrder.getTotalAmount());

        try {
            OrderCreatedEvent event = OrderCreatedEvent
                    .builder()
                    .orderId(savedOrder.getId())
                    .customerId(savedOrder.getCustomerId())
                    .totalAmount(savedOrder.getTotalAmount())
                    .payload(savedOrder.getOrderItems().stream()
                            .map(item -> new OrderItemPayload(item.getProductName(), item.getQuantity(), item.getUnitPrice()))
                            .toList())
                    .build();
            
            log.info("Publishing OrderCreatedEvent for orderId: {}", savedOrder.getId());
            eventBus.publish(event);
            log.info("OrderCreatedEvent published successfully for orderId: {}", savedOrder.getId());
        } catch (Exception e) {
            log.error("Failed to publish OrderCreatedEvent for orderId: {}. Error: {}",
                    savedOrder.getId(), e.getMessage(), e);
            throw new EventPublisherException("Failed to publish event");
        }

        return CreateOrderResponseDto.builder().orderId(savedOrder.getId()).status(OrderStatus.ORDER_CREATED).build();
    }
}
