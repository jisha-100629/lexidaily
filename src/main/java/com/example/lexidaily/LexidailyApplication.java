package com.example.lexidaily;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling 
public class LexidailyApplication {
    public static void main(String[] args) {
        SpringApplication.run(LexidailyApplication.class, args);
    }
}