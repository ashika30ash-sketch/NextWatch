package com.nextwatch.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nextwatch.backend.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
}