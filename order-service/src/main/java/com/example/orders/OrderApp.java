package main.java.com.example.orders;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class OrderApp {
    public static void main(String[] args) {
        System.setProperty("server.port", "8082");
        System.setProperty("spring.datasource.url", "jdbc:sqlite:orders.db");
        SpringApplication.run(OrderApp.class, args);
    }
}