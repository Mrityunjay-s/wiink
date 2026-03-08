package com.wiinkco.wiink.comman.response;


import com.wiinkco.wiink.auth.enums.ApiStatus;

import java.time.LocalDateTime;

public record ApiResponse<T>(
        ApiStatus status,
        String message,
         T data,
        LocalDateTime timestamp
) {
    public ApiResponse(ApiStatus status, String message, T data) {
        this(status, message, data, LocalDateTime.now());
    }
}