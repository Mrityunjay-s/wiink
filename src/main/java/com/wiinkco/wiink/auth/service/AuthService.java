package com.wiinkco.wiink.auth.service;

import com.wiinkco.wiink.auth.controller.dtos.LoginRequest;
import com.wiinkco.wiink.auth.controller.dtos.RegisterUserDto;
import com.wiinkco.wiink.auth.controller.dtos.TokenResponse;
import com.wiinkco.wiink.auth.controller.dtos.UserResponseDto;

public interface AuthService {
    UserResponseDto registerUser(RegisterUserDto userDto);
    TokenResponse login(LoginRequest loginRequest);
}
