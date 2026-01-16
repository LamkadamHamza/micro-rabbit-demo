package com.lamkadam.orderservice.service;


import com.lamkadam.orderservice.dtos.CreateOrderRequest;
import com.lamkadam.orderservice.dtos.OrderCreatedEvent;
import com.lamkadam.orderservice.entities.Order;
import com.lamkadam.orderservice.messaging.OrderEventPublisher;
import com.lamkadam.orderservice.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class OrderService {



    private final OrderRepository orderRepository;
    private final OrderEventPublisher publisher;

    public OrderService(OrderRepository orderRepository, OrderEventPublisher publisher) {
        this.orderRepository = orderRepository;
        this.publisher = publisher;
    }

    public Order create(CreateOrderRequest req) {
        Order order = Order.builder()
                .customerName(req.customerName())
                .amount(req.amount())
                .status("PENDING")
                .createdAt(Instant.now())
                .build();

        Order saved = orderRepository.save(order);

        publisher.publishOrderCreated(new OrderCreatedEvent(
                saved.getId(),
                saved.getCustomerName(),
                saved.getAmount(),
                saved.getCreatedAt()
        ));

        return saved;
    }

    public List<Order> findAll() {
        return orderRepository.findAll();
    }
}
