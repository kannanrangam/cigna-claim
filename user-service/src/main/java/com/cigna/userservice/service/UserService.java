package com.cigna.userservice.service;

import com.cigna.userservice.model.User;
import com.cigna.userservice.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public User createUser(User user) {
        user.setUserId(UUID.randomUUID().toString());
        return repository.save(user);
    }

    public User getUser(String userId) {
        return repository.findById(userId).orElse(null);
    }
}
