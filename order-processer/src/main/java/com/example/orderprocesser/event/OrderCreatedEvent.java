package com.example.orderprocesser.event;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@Builder
public class OrderCreatedEvent {
    private UUID orderId;
    private UUID customerId;
    BigDecimal totalAmount;
    List<OrderItemPayload> payload;
}
