package com.example.orderservice.service;

import com.example.orderservice.client.ProductClient;
import com.example.orderservice.dto.ProductDto;
import com.example.orderservice.model.Order;
import com.example.orderservice.repository.OrderRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {
    private final OrderRepository orderRepository;
    private final ProductClient productClient;

    @CircuitBreaker(name = "productService", fallbackMethod = "fallbackCreateOrder")
    public Order createOrder(Long productId, Integer quantity) {
        log.info("Calling product-service for product id: {}", productId);
        ProductDto product = productClient.getProductById(productId);

        Order order = Order.builder()
                .productId(productId)
                .quantity(quantity)
                .totalPrice(product.getPrice() * quantity)
                .orderDate(LocalDateTime.now())
                .build();

        return orderRepository.save(order);
    }

    public Order fallbackCreateOrder(Long productId, Integer quantity, Throwable throwable) {
        log.error("Product service is down! Fallback executed. Error: {}", throwable.getMessage());
        return Order.builder()
                .productId(productId)
                .quantity(quantity)
                .totalPrice(0.0) // Or handle as per business logic
                .orderDate(LocalDateTime.now())
                .build();
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
}
