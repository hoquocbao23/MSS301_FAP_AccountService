package com.sba302.s1accountserviceproject.mapper;

import com.sba302.s1accountserviceproject.dto.request.AccountRequest;
import com.sba302.s1accountserviceproject.dto.response.AccountResponse;
import com.sba302.s1accountserviceproject.entity.Account;
import org.springframework.stereotype.Component;

@Component
public class AccountMapper {
    public AccountResponse toDto(Account account) {
        if (account == null) {
            return null;
        }
        return AccountResponse.builder()
                .accountId(account.getAccountId())
                .accountName(account.getAccountName())
                .email(account.getEmail())
                .password(account.getPassword())
                .roleName(account.getRole() != null ? account.getRole().getRoleName() : null)
                .build();
    }
}
