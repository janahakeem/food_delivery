package com.example.restaurant;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class RestaurantApp {
    public static void main(String[] args) {
        System.setProperty("server.port", "8081");
        System.setProperty("spring.datasource.url", "jdbc:sqlite:restaurant.db");
        SpringApplication.run(RestaurantApp.class, args);
    }
}