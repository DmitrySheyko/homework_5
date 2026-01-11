package com.example.demo.repository;

import com.example.demo.entity.Order;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class OrderRepository {

    private final EntityManager entityManager;

    /*
     Метод для записи сущности Order в БД.
     */
    @Transactional
    public Order save(Order order) {
        entityManager.persist(order);
        entityManager.flush();
        return order;
    }

}