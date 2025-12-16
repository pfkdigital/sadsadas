package com.example.orderapi.controller;

import com.example.orderapi.dto.CreateOrderRequestDto;
import com.example.orderapi.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
@Slf4j
public class OrderController {

    private final OrderService orderService;

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("OK");
    }

    @PostMapping
    public ResponseEntity<?> getOrders (@Valid @RequestBody CreateOrderRequestDto requestDto) {
        log.info("Received order creation request for customerId: {}, items count: {}, totalAmount: {}",
                requestDto.getCustomerId(), requestDto.getOrderItems().size(), requestDto.getTotalAmount());
        
        var response = orderService.createOrder(requestDto);
        
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}
