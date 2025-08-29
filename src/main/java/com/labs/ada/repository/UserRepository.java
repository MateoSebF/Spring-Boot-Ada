package com.labs.ada.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.labs.ada.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
}