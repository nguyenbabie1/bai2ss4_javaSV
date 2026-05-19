package org.example.b2.service;

import lombok.RequiredArgsConstructor;
import org.example.b2.entity.Order;
import org.example.b2.repository.OrderRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;
    public Order save(Order order) {
        return orderRepository.save(order);
    }
}
