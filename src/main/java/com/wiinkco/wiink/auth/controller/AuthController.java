package com.wiinkco.wiink.auth.controller;

import com.wiinkco.wiink.auth.controller.dtos.LoginRequest;
import com.wiinkco.wiink.auth.controller.dtos.RegisterUserDto;
import com.wiinkco.wiink.auth.controller.dtos.TokenResponse;
import com.wiinkco.wiink.auth.controller.dtos.UserResponseDto;
import com.wiinkco.wiink.auth.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Auth", description = "Endpoints for user authentication — register, login, and token management")
@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @Operation(
            summary = "Login API",
            description = "User gets logged-in and in return he will get access token and refresh token"
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "201",
                    description = "User logged in successfully",
                    content = @Content(schema = @Schema(implementation = TokenResponse.class))
            ),
    })
    @PostMapping("/login")
    public ResponseEntity<TokenResponse> login(@Valid @RequestBody LoginRequest loginRequest) {
        TokenResponse login = authService.login(loginRequest);
        return ResponseEntity.status(HttpStatus.OK).body(login);
    }

    @Operation(
            summary = "Register",
            description = "Creates a new user account with the provided details. Returns the created user profile."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "User registered successfully",
                    content = @Content(schema = @Schema(implementation = RegisterUserDto.class))
            )
    })
    @PostMapping("/register")
    public ResponseEntity<UserResponseDto> createUser(@Valid @RequestBody RegisterUserDto user) {
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.registerUser(user));
    }
}
