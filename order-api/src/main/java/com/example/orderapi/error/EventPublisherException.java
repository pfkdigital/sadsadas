package com.example.orderapi.error;

public class EventPublisherException extends RuntimeException {
    public EventPublisherException(String message) {
        super(message);
    }
}
