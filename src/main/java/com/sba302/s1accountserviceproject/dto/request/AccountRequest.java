package com.sba302.s1accountserviceproject.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AccountRequest(
        @NotBlank(message = "Account name is required")
        @Size(min = 2, max = 50, message = "Account name must be between 2 and 50 characters")
        String accountName,
        
        @NotBlank(message = "Email is required")
        @Email(message = "Email should be valid")
        String email,
        
        @NotBlank(message = "Password is required")
        @Size(min = 6, message = "Password must be at least 6 characters long")
        String password,
        
        @NotBlank(message = "Role name is required")
        String roleName
) {
}
