package com.lamkadam.orderservice.dtos;

import java.math.BigDecimal;
import java.time.Instant;

public record OrderCreatedEvent(Long orderId,
                                String customerName,
                                BigDecimal amount,
                                Instant createdAt) {
}
