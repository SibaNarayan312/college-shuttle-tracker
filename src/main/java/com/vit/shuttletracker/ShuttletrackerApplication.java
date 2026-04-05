package com.vit.shuttletracker;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class ShuttletrackerApplication {

    public static void main(String[] args) {
        SpringApplication.run(ShuttletrackerApplication.class, args);
    }

}