package com.example.demo.repository;

import com.example.demo.entity.User;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class UserRepository {

    private final EntityManager entityManager;

    /*
    Метод для записи сущности User в БД.
    */
    @Transactional
    public User save(User user) {
        entityManager.persist(user);
        entityManager.flush();
        return user;
    }

}