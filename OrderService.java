package com.company.order;

import java.util.Optional;

//Testing automnated AXIOM code review trigger
public class OrderService {
    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public Optional<String> findOrderSummary(String orderId) {
        if (orderId == null || orderId.isBlank()) {
            throw new IllegalArgumentException("Order ID must not be blank");
        }
        return orderRepository.findSummaryById(orderId);
    }
}
