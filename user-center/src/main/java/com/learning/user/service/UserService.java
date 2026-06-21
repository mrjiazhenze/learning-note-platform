package com.learning.user.service;

import com.learning.user.dto.LoginRequest;
import com.learning.user.dto.LoginResponse;
import com.learning.user.dto.RegisterRequest;
import com.learning.user.entity.User;

public interface UserService {
    void register(RegisterRequest request);
    LoginResponse login(LoginRequest request);
    User getById(Long id);
    User getByUsername(String username);
}
