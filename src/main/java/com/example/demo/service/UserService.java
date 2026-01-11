package com.example.demo.service;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    /*
    Метод для создания объектов User
     */
    public User createuser(String name, String email) {
        User user = User.builder()
                .name(name)
                .email(email)
                .createdAt(LocalDateTime.now())
                .build();

        user = userRepository.save(user);
        System.out.println("User saved: " + user);
        return user;
    }

}