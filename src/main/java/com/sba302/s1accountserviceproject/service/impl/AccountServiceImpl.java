package com.sba302.s1accountserviceproject.service.impl;

import com.sba302.s1accountserviceproject.dto.request.AccountRequest;
import com.sba302.s1accountserviceproject.dto.response.AccountResponse;
import com.sba302.s1accountserviceproject.entity.Role;
import com.sba302.s1accountserviceproject.exception.ResourceNotFoundException;
import com.sba302.s1accountserviceproject.mapper.AccountMapper;
import com.sba302.s1accountserviceproject.entity.Account;
import com.sba302.s1accountserviceproject.repository.AccountRepository;
import com.sba302.s1accountserviceproject.repository.RoleRepository;
import com.sba302.s1accountserviceproject.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import javax.security.auth.login.AccountNotFoundException;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {

    private final RoleRepository roleRepository;
    private final AccountRepository accountRepository;
    private final AccountMapper accountMapper;

    @Override
    public List<AccountResponse> getAllAccounts() {
        return accountRepository.findAll().stream()
                .map(accountMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public AccountResponse getAccountById(int id) {
        Account account = accountRepository.findByAccountId(id);
        if (account == null) {
            throw new ResourceNotFoundException("Account with id: " + id + " not found");
        }
        return accountMapper.toDto(account);
    }

    @Override
    public AccountResponse updateAccount(int id, AccountRequest request) {
        Account account = accountRepository.findByAccountId(id);
        if (account == null) {
            throw new ResourceNotFoundException("Account with id: " + id + " not found");
        }
        
        // Check if email is being changed and if the new email already exists
        Account existingAccountWithEmail = accountRepository.findByEmail(request.email());
        if (existingAccountWithEmail != null && existingAccountWithEmail.getAccountId() != id) {
            throw new IllegalArgumentException("Email already exists: " + request.email());
        }
        
        Role role = roleRepository.findByRoleName(request.roleName());
        if (role == null) {
            throw new ResourceNotFoundException("Role with name: " + request.roleName() + " not found");
        }
        
        account.setAccountName(request.accountName());
        account.setEmail(request.email());
        account.setPassword(request.password());
        account.setRole(role);
        accountRepository.save(account);
        return accountMapper.toDto(account);
    }

    @Override
    public void deleteAccount(int id) {
        Account account = accountRepository.findByAccountId(id);
        if (account == null) {
            throw new ResourceNotFoundException("Account with id: " + id + " not found");
        }
        accountRepository.deleteById(id);
    }

    @Override
    public AccountResponse createAccount(AccountRequest request) {
        // Check if email already exists
        Account existingAccount = accountRepository.findByEmail(request.email());
        if (existingAccount != null) {
            throw new IllegalArgumentException("Email already exists: " + request.email());
        }
        
        Role role = roleRepository.findByRoleName(request.roleName());
        if (role == null) {
            throw new ResourceNotFoundException("Role with name: " + request.roleName() + " not found");
        }
        
        Account account = new Account();
        account.setAccountName(request.accountName());
        account.setEmail(request.email());
        account.setPassword(request.password());
        account.setRole(role);
        accountRepository.save(account);
        return accountMapper.toDto(account);
    }

    @Override
    public List<AccountResponse> searchAccounts(String accountName, String email) {
        List<Account> accounts = accountRepository.searchAccounts(accountName, email);
        return accounts.stream()
                .map(accountMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<AccountResponse> getAccountsByRole(String roleName) {
        List<Account> accounts = accountRepository.findByRoleName(roleName);
        return accounts.stream()
                .map(accountMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public void updatePassword(int id, String newPassword) {
        Account account = accountRepository.findByAccountId(id);
        if (account == null) {
            throw new ResourceNotFoundException("Account with id: " + id + " not found");
        }
        
        if (newPassword == null || newPassword.trim().isEmpty()) {
            throw new IllegalArgumentException("Password cannot be empty");
        }
        
        if (newPassword.length() < 6) {
            throw new IllegalArgumentException("Password must be at least 6 characters long");
        }
        
        account.setPassword(newPassword);
        accountRepository.save(account);
    }
}
