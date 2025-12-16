package com.example.orderapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;


@AllArgsConstructor
@NoArgsConstructor
@Getter
public class CreateOrderRequestDto {
    @NotBlank
    private UUID customerId;

    @Positive
    private BigDecimal totalAmount;

    @NotEmpty
    private List<OrderItemDto> orderItems;
}
