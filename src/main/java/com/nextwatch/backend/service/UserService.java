package com.nextwatch.backend.service;

import com.nextwatch.backend.entity.User;
import com.nextwatch.backend.dto.request.CreateUserRequest;

public interface UserService {
    User getUserById(Long id);
    User createUser(CreateUserRequest request);
}
