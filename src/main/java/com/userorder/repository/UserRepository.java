package com.userorder.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.userorder.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
    
}
