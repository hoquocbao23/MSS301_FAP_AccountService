package com.sba302.s1accountserviceproject.service;

import com.sba302.s1accountserviceproject.dto.request.AccountRequest;
import com.sba302.s1accountserviceproject.dto.response.AccountResponse;

import java.util.List;

public interface AccountService {
    List<AccountResponse> getAllAccounts();
    AccountResponse getAccountById(int id);
    AccountResponse updateAccount(int id, AccountRequest request);
    void deleteAccount(int id);
    AccountResponse createAccount(AccountRequest request);
    
    // Additional search and utility methods
    List<AccountResponse> searchAccounts(String accountName, String email);
    List<AccountResponse> getAccountsByRole(String roleName);
    void updatePassword(int id, String newPassword);
}
