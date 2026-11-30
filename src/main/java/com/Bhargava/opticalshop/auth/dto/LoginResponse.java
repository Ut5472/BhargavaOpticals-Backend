
package com.bhargava.opticalshop.auth.dto;

public record LoginResponse(
        Long userId,
        String username,
        String fullName,
        String role
) {
}
