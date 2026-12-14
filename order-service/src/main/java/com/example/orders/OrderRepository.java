package com.example.orders;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

@Repository
public class OrderRepository {
    private final JdbcClient db;

    public OrderRepository(JdbcClient db) {
        this.db = db;
        db.sql("CREATE TABLE IF NOT EXISTS orders (customer TEXT, item TEXT)").update();
    }

    public void save(String customer, String item) {
        db.sql("INSERT INTO orders VALUES (?, ?)").params(customer, item).update();
    }
}