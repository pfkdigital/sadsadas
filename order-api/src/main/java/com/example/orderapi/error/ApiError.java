package com.example.orderapi.error;

import lombok.Builder;

import java.time.Instant;
import java.util.Map;

@Builder
public class ApiError {
    private String message;
    private int status;
    private Instant timestamp;
    private Map<String,String> fields;
}
