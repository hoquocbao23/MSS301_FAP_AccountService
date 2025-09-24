package com.sba302.s1accountserviceproject.controller;

import com.sba302.s1accountserviceproject.dto.request.AccountRequest;
import com.sba302.s1accountserviceproject.dto.request.PasswordUpdateRequest;
import com.sba302.s1accountserviceproject.entity.Account;
import com.sba302.s1accountserviceproject.service.AccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/account")
public class AccountController {
    private final AccountService accountService;

    @GetMapping("/{id}")
    public ResponseEntity<?> getAccount(@PathVariable int id) {
        return ResponseEntity.ok(
                accountService.getAccountById(id)

        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateAccount(@PathVariable int id, @Valid @RequestBody AccountRequest request) {
        return ResponseEntity.ok(
            accountService.updateAccount(id, request)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteAccount(@PathVariable int id) {
        accountService.deleteAccount(id);
        return new ResponseEntity<>(
                String.format("Account with id %d deleted successfully", id),
                HttpStatus.NO_CONTENT
        );
    }

    @GetMapping()
    public ResponseEntity<?> getAllAccount() {
        return ResponseEntity.ok(
                accountService.getAllAccounts()

        );
    }

    @PostMapping()
    public ResponseEntity<?> createAccount(@Valid @RequestBody AccountRequest request) {
        return new ResponseEntity<>(
                accountService.createAccount(request), 
                HttpStatus.CREATED
        );
    }

    @GetMapping("/search")
    public ResponseEntity<?> searchAccounts(@RequestParam(required = false) String accountName,
                                          @RequestParam(required = false) String email) {
        return ResponseEntity.ok(
                accountService.searchAccounts(accountName, email)
        );
    }

    @GetMapping("/role/{roleName}")
    public ResponseEntity<?> getAccountsByRole(@PathVariable String roleName) {
        return ResponseEntity.ok(
                accountService.getAccountsByRole(roleName)
        );
    }

    @PatchMapping("/{id}/password")
    public ResponseEntity<?> updatePassword(@PathVariable int id, 
                                          @Valid @RequestBody PasswordUpdateRequest request) {
        accountService.updatePassword(id, request.newPassword());
        return ResponseEntity.ok(
                String.format("Password updated successfully for account with id %d", id)
        );
    }

    @GetMapping("/count")
    public ResponseEntity<?> getAccountCount() {
        return ResponseEntity.ok(
                String.format("Total accounts: %d", accountService.getAllAccounts().size())
        );
    }
}
