package com.wiinkco.wiink.auth.controller.dtos;

import com.wiinkco.wiink.auth.enums.Provider;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.Instant;
import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RegisterUserDto {

    @Email(message = "Invalid email format")
    @NotBlank(message = "Email is required")
    private String email;

    @NotBlank(message = "Password is required")
    @Size(min = 8, message = "Password must be at least 8 characters")
    private String password;

    @NotBlank(message = "Confirm password is required")
    private String confirmPassword;

    @NotBlank(message = "Name is required")
    @Size(min = 3, max = 120)
    private String name;

    @Size(min = 3, max = 120)
    @NotBlank(message = "Username is required")
    private String username;

    @Builder.Default
    private Provider provider = Provider.LOCAL;

}
