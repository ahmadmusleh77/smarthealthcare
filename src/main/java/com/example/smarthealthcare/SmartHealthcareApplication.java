package com.example.smarthealthcare;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class SmartHealthcareApplication {
    public static void main(String[] args) {
        SpringApplication.run(SmartHealthcareApplication.class, args);
    }
}
