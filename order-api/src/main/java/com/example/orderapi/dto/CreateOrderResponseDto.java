package com.example.orderapi.dto;

import com.example.orderapi.domain.OrderStatus;
import lombok.*;

import java.util.UUID;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreateOrderResponseDto {
    private UUID orderId;
    private OrderStatus status;
}
