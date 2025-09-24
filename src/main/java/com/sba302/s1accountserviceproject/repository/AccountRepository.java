package com.sba302.s1accountserviceproject.repository;

import com.sba302.s1accountserviceproject.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface AccountRepository extends JpaRepository<Account, Integer> {
    Account findByAccountName(String accountName);
    Account findByEmail(String email);
    Account findByAccountId(int id);
    
    // Search methods
    List<Account> findByAccountNameContainingIgnoreCaseOrEmailContainingIgnoreCase(
            String accountName, String email);
    
    @Query("SELECT a FROM Account a WHERE " +
           "(:accountName IS NULL OR LOWER(a.accountName) LIKE LOWER(CONCAT('%', :accountName, '%'))) AND " +
           "(:email IS NULL OR LOWER(a.email) LIKE LOWER(CONCAT('%', :email, '%')))")
    List<Account> searchAccounts(@Param("accountName") String accountName, @Param("email") String email);
    
    // Find by role name
    @Query("SELECT a FROM Account a WHERE a.role.roleName = :roleName")
    List<Account> findByRoleName(@Param("roleName") String roleName);
}
