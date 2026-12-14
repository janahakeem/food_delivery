package com.example.orders;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class OrderService {
    private final OrderRepository repository;

    public OrderService(OrderRepository repository) {
        this.repository = repository;
    }

    public String placeOrder(String customer, String item) {
        // ask the Restaurant service for the price
        Double price = RestClient.create().get()
                .uri("http://localhost:8081/menu/price?item={item}", item)
                .retrieve().body(Double.class);
        if (price == null) return "Error: not on the menu";
        repository.save(customer, item);
        return "Order for " + item + " costs " + price + " EGP";
    }
}