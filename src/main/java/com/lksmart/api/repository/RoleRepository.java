package com.lksmart.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lksmart.api.entity.Role;

public interface RoleRepository extends JpaRepository<Role, Long> {
    
}
