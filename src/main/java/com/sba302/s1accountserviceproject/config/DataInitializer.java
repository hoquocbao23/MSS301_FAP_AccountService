package com.sba302.s1accountserviceproject.config;

import com.sba302.s1accountserviceproject.entity.Account;
import com.sba302.s1accountserviceproject.entity.Role;
import com.sba302.s1accountserviceproject.repository.AccountRepository;
import com.sba302.s1accountserviceproject.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final AccountRepository accountRepository;
    private final RoleRepository roleRepository;

    @Override
    public void run(String... args) throws Exception {
        // Skip if data already exists, skipping initialization
        if (roleRepository.count() > 0 || accountRepository.count() > 0) {
            System.out.println("Data already exists, skipping initialization");
            return;
        }

        // Create roles
        Role adminRole = new Role();
        adminRole.setRoleName("ADMIN");
        roleRepository.save(adminRole);

        Role userRole = new Role();
        userRole.setRoleName("USER");
        roleRepository.save(userRole);

        Role managerRole = new Role();
        managerRole.setRoleName("MANAGER");
        roleRepository.save(managerRole);

        // Create accounts
        Account admin = new Account();
        admin.setAccountName("admin");
        admin.setEmail("admin@example.com");
        admin.setPassword("admin123"); // Plain text password
        admin.setRole(adminRole);
        accountRepository.save(admin);

        Account user = new Account();
        user.setAccountName("user");
        user.setEmail("user@example.com");
        user.setPassword("user123"); // Plain text password
        user.setRole(userRole);
        accountRepository.save(user);

        Account manager = new Account();
        manager.setAccountName("manager");
        manager.setEmail("manager@example.com");
        manager.setPassword("manager123"); // Plain text password
        manager.setRole(managerRole);
        accountRepository.save(manager);

        // Additional test users
        Account testUser1 = new Account();
        testUser1.setAccountName("john_doe");
        testUser1.setEmail("john.doe@example.com");
        testUser1.setPassword("password123");
        testUser1.setRole(userRole);
        accountRepository.save(testUser1);

        Account testUser2 = new Account();
        testUser2.setAccountName("jane_smith");
        testUser2.setEmail("jane.smith@example.com");
        testUser2.setPassword("password123");
        testUser2.setRole(userRole);
        accountRepository.save(testUser2);

        System.out.println("Data initialized successfully!");
        System.out.println("Created " + roleRepository.count() + " roles");
        System.out.println("Created " + accountRepository.count() + " accounts");
    }
}