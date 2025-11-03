package com.mnc.auth.repository;

import com.mnc.auth.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    // to check if email or username already exists (for signup validations)
    Optional<User> findByEmail(String email);
    Optional<User> findByUsername(String username);
}
