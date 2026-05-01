package com.example.handloom_backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.example.handloom_backend")
public class HandloomBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(HandloomBackendApplication.class, args);
    }
}