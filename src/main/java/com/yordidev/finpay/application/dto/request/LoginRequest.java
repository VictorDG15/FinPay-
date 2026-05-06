package com.yordidev.finpay.application.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;


@Data
@Schema(description = "Login credentials")
public class LoginRequest {

    @NotBlank(message = "Username is required")
    @Schema(description = "Registered username", example = "merchant_user")
    private String username;

    @NotBlank(message = "Password is required")
    @Schema(description = "Account password", example = "SecureP@ss123")
    private String password;
}