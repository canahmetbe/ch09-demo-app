package com.example.demoapp;

import java.util.list;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframewokr.web.bind.annotation.RestController;

@RestController
public class OrderController {
    private OrderRepository repository;

    public OrderController(OrderRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/orders")
    List<Order> all() {
      return repository.findAll();
    }
}
