package com.wiinkco.wiink.auth.controller.dtos;

public record TokenResponse(
        String accessToken,
        String refreshToken,
        long expireIn,
        String tokenType,
        UserResponseDto user
) {

    public static TokenResponse of(String accessToken,
                                   String refreshToken,
                                   long expireIn,
                                   UserResponseDto user
    ) {
        return new TokenResponse(accessToken, refreshToken, expireIn, "Bearer", user);
    }
}
