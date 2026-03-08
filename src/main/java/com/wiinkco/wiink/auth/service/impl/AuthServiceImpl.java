package com.wiinkco.wiink.auth.service.impl;

import com.wiinkco.wiink.auth.controller.dtos.LoginRequest;
import com.wiinkco.wiink.auth.controller.dtos.RegisterUserDto;
import com.wiinkco.wiink.auth.controller.dtos.TokenResponse;
import com.wiinkco.wiink.auth.controller.dtos.UserResponseDto;
import com.wiinkco.wiink.auth.domain.Role;
import com.wiinkco.wiink.auth.domain.User;
import com.wiinkco.wiink.auth.enums.Provider;
import com.wiinkco.wiink.auth.infrastructure.JwtService;
import com.wiinkco.wiink.auth.repository.AuthRepository;
import com.wiinkco.wiink.auth.repository.RoleRepository;
import com.wiinkco.wiink.auth.service.AuthService;
import com.wiinkco.wiink.comman.exceptions.ResourceExistsException;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;
import java.util.stream.Collectors;

@Slf4j
@Service
public class AuthServiceImpl implements AuthService {

    private final AuthRepository authRepository;
    private final RoleRepository roleRepository;
    private final ModelMapper modelMapper;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    public AuthServiceImpl(AuthRepository authRepository, RoleRepository roleRepository, ModelMapper modelMapper, PasswordEncoder passwordEncoder, JwtService jwtService, AuthenticationManager authenticationManager) {
        this.authRepository = authRepository;
        this.roleRepository = roleRepository;
        this.modelMapper = modelMapper;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
    }


    @Override
    @Transactional
    public UserResponseDto registerUser(RegisterUserDto userDto) {

        if(authRepository.existsByEmail(userDto.getEmail()))
            throw new ResourceExistsException("Email already exists");

        if(!userDto.getPassword().equals(userDto.getConfirmPassword()))
            throw new IllegalArgumentException("Passwords do not match");

        Role role = roleRepository.findByName("ADMIN")
                .orElseThrow(() -> new RuntimeException("Role not found"));

        User user = User.builder()
                .email(userDto.getEmail())
                .name(userDto.getName())
                .username(userDto.getUsername())
                .password(passwordEncoder.encode(userDto.getPassword()))
                .provider(Provider.LOCAL)
                .build();

        user.setRoles(Set.of(role));

        User saved = authRepository.save(user);

        return modelMapper.map(saved, UserResponseDto.class);
    }

    @Override
    public TokenResponse login(LoginRequest loginRequest) {

        Authentication authenticate = authenticate(loginRequest);
        log.debug("Authenticating user {}", authenticate.getName());
        User user = authRepository.findByEmail(loginRequest.username()).orElseThrow(()->new BadCredentialsException("Invalid Username"));
        if (!user.isEnabled()) {
            throw new DisabledException("User is disabled");
        }
        String accessToken = jwtService.generateAccessToken(user);
        log.debug("Generated access token {}", accessToken);
        return TokenResponse.of(accessToken, "", jwtService.getAccessTTLSeconds(), modelMapper.map(user, UserResponseDto.class));
    }

    private Authentication authenticate(LoginRequest loginRequest) {
        try {
            return authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginRequest.username(), loginRequest.password()));
        } catch (Exception e) {
            throw new BadCredentialsException("Invalid Credentials");
        }
    }
}
