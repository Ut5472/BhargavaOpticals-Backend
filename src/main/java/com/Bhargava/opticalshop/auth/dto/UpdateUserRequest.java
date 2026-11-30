package com.bhargava.opticalshop.auth.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record UpdateUserRequest(
        @NotBlank @Size(max = 50) String username,
        @NotBlank @Size(max = 100) String fullName,
        @NotBlank String role,
        @NotNull Boolean active,
        @Size(max = 255) String contactNumber
) {
}
