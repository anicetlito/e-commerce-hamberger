package com.burgeur.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.burgeur.model.Role;

public interface RoleRepository extends JpaRepository<Role, Integer>{

}
