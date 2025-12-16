package com.example.orderprocesser;

import org.springframework.boot.SpringApplication;

public class TestOrderProcesserApplication {

    public static void main(String[] args) {
        SpringApplication.from(OrderProcesserApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
