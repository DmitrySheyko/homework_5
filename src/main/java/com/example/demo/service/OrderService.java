package com.example.demo.service;

import com.example.demo.entity.Order;
import com.example.demo.entity.User;
import com.example.demo.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;

    /*
    Метод для создания объектов Order
    */
    public Order createOrder(User user, String productName, Integer quantity) {

        Order order = Order.builder()
                .user(user)
                .productName(productName)
                .quantity(quantity)
                .orderDate(LocalDateTime.now())
                .build();

        order = orderRepository.save(order);
        System.out.println(order);
        return order;
    }

}
