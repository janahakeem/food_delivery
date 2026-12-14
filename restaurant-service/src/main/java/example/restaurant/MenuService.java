package com.example.restaurant;

import org.springframework.stereotype.Service;

@Service
public class MenuService {
    private final MenuRepository repository;

    public MenuService(MenuRepository repository) {
        this.repository = repository;
    }

    public Double getPrice(String item) {
        return repository.findPrice(item);
    }
}