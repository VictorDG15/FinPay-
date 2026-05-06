package com.yordidev.finpay.domain.model;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

import com.yordidev.finpay.domain.model.enums.Role;

@Getter
@Builder
public class User {

    private final Long id;
    private final String username;
    private final String email;
    private final String password;  // BCrypt-hashed
    private final Role role;
    private final boolean enabled;
    private final Long merchantId;   // Logical tenant ID
    private final LocalDateTime createdAt;
    private final LocalDateTime updatedAt;
}
