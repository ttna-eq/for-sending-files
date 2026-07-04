package com.example.bbltest.service;

import com.example.bbltest.exception.BadRequestException;
import com.example.bbltest.exception.UserNotFoundException;
import com.example.bbltest.model.User;
import com.example.bbltest.repository.UserRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User getUserById(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found"));
    }

    public User createUser(User user) {
        validateUser(user);
        return userRepository.saveNew(user);
    }

    public User updateUser(Long userId, User user) {
        validateUser(user);
        if (!userRepository.existsById(userId)) {
            throw new UserNotFoundException("User not found");
        }
        return userRepository.update(userId, user);
    }

    public void deleteUser(Long userId) {
        if (!userRepository.existsById(userId)) {
            throw new UserNotFoundException("User not found");
        }
        userRepository.deleteById(userId);
    }

    private void validateUser(User user) {
        if (user == null) {
            throw new BadRequestException("Request body is required");
        }
        if (isBlank(user.name())) {
            throw new BadRequestException("Name is required");
        }
        if (isBlank(user.username())) {
            throw new BadRequestException("Username is required");
        }
        if (isBlank(user.email())) {
            throw new BadRequestException("Email is required");
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
