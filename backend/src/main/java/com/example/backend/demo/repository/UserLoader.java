package com.example.backend.demo.repository;

import com.example.backend.demo.entity.User;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UserLoader {

    @Bean
    CommandLineRunner init(UserRepository repository) {
        return args -> {
            repository.save(new User(null, "Alice", 20));
            repository.save(new User(null, "Bob", 22));
            repository.save(new User(null, "Charlie",40));
        };
    }
}
