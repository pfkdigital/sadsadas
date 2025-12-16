package com.example.orderapi.event;

import java.math.BigDecimal;

public record OrderItemPayload(String productName,
                               int quantity,
                               BigDecimal price) {

}
