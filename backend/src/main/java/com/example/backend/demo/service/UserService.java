package com.example.backend.demo.service;

import com.example.backend.demo.entity.User;
import com.example.backend.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public String getUserNames() {
        List<User> users = userRepository.findAll();
        return users.stream()
                .map(User::getName)
                .collect(Collectors.joining(", "));
    }
}
