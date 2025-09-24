package com.sba302.s1accountserviceproject.repository;

import com.sba302.s1accountserviceproject.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, Integer> {
    Role findByRoleName(String name);
    Role findByRoleId(int id);
}
