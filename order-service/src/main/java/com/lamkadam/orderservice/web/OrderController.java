package com.lamkadam.orderservice.web;


import com.lamkadam.orderservice.dtos.CreateOrderRequest;
import com.lamkadam.orderservice.entities.Order;
import com.lamkadam.orderservice.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "*")
public class OrderController {


    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping
    public Order create(@RequestBody @Valid CreateOrderRequest req) {
        return service.create(req);
    }


    @GetMapping
    public List<Order> all() {
        return service.findAll();
    }
}
