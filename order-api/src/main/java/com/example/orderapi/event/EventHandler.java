package com.example.orderapi.event;

@FunctionalInterface
public interface EventHandler<T> {
    void handle(T event);
}
