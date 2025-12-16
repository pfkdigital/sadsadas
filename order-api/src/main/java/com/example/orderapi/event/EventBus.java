package com.example.orderapi.event;

public interface EventBus {
    <T> void publish(T event);
    <T> void subscribe(Class<T> eventType, EventHandler<T> listener);
}
