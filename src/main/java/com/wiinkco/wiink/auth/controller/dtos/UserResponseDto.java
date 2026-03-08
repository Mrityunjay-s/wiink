package com.wiinkco.wiink.auth.controller.dtos;

import com.wiinkco.wiink.auth.enums.Provider;
import lombok.*;

import java.time.Instant;
import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserResponseDto {
    private String email;
    private String name;
    private String username;
    private boolean isActive;

}
