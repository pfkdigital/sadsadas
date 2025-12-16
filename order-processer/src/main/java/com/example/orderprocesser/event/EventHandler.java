package com.example.orderprocesser.event;

@FunctionalInterface
public interface EventHandler<T> {
    void handle(T event);
}
