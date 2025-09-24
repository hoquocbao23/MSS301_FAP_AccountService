package com.sba302.s1accountserviceproject.dto.response;

import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Builder;

@Builder
public record AccountResponse(
        int accountId,
        String accountName,
        String email,
        String password,
        String roleName
) {
}
