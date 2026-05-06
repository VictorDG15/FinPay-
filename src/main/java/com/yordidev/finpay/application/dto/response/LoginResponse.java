package com.yordidev.finpay.application.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;


@Data
@Builder
@Schema(description = "JWT authentication response")
public class LoginResponse {

    @Schema(description = "Bearer JWT token for subsequent requests")
    private String accessToken;

    @Schema(description = "Token type", example = "Bearer")
    private String tokenType;

    @Schema(description = "Token expiry in seconds", example = "86400")
    private Long expiresIn;

    @Schema(description = "Authenticated user's username", example = "merchant_user")
    private String username;

    @Schema(description = "Assigned role", example = "USER")
    private String role;
}
