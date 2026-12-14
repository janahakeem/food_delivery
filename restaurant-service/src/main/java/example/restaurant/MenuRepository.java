package com.example.restaurant;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

@Repository
public class MenuRepository {
    private final JdbcClient db;

    public MenuRepository(JdbcClient db) {
        this.db = db;
        db.sql("CREATE TABLE IF NOT EXISTS menu (item TEXT PRIMARY KEY, price REAL)").update();
        db.sql("INSERT OR IGNORE INTO menu VALUES ('pizza', 120.0), ('burger', 90.0)").update();
    }

    public Double findPrice(String item) {
        return db.sql("SELECT price FROM menu WHERE item = ?")
                .param(item).query(Double.class).optional().orElse(null);
    }
}