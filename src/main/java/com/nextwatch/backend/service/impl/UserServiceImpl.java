package com.nextwatch.backend.service.impl;

import org.springframework.stereotype.Service;

import com.nextwatch.backend.entity.User;
import com.nextwatch.backend.exception.UserNotFoundException;
import com.nextwatch.backend.repository.UserRepository;
import com.nextwatch.backend.service.UserService;
import com.nextwatch.backend.dto.request.CreateUserRequest;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    public UserServiceImpl(UserRepository userRepository) {
    this.userRepository = userRepository;
    }
    @Override
    public User getUserById(Long id) {
        return userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("User not found with id: " + id));
    }
    @Override
    public User createUser(CreateUserRequest request) {
        User user = new User(request.getUsername(), request.getEmail());
        return userRepository.save(user);
    }
    
}