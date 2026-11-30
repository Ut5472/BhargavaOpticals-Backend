package com.bhargava.opticalshop.auth.dto;

import java.time.OffsetDateTime;

public record UserResponse(
        Long userId,
        String username,
        String fullName,
        String role,
        boolean active,
        OffsetDateTime createdAt,
        String contactNumber
) {
}
