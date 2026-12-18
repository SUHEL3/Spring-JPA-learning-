package com.example.jpa_learning.repository;

import com.example.jpa_learning.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {
}
