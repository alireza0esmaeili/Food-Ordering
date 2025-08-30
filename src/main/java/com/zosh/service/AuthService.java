package com.zosh.service;

import com.zosh.dto.AuthResponse;
import com.zosh.dto.LoginRequest;
import com.zosh.dto.RegisterRequest;
import com.zosh.entity.User;

public interface AuthService {

    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);

}
