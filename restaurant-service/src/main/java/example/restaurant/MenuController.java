package com.example.restaurant;

import org.springframework.web.bind.annotation.*;

@RestController
public class MenuController {
    private final MenuService service;

    public MenuController(MenuService service) {
        this.service = service;
    }

    @GetMapping("/menu/price")
    public Double price(@RequestParam String item) {
        return service.getPrice(item);
    }
}