package com.busbooking.repository;

import com.busbooking.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * JPA Repository for User entity.
 * Replaces flat file read/write in FileUtil for users.txt
 */
@Repository
public interface UserRepository extends JpaRepository<User, String> {

    // Same logic as original: find by username + password
    Optional<User> findByUsernameAndPassword(String username, String password);

    // Check if username already exists (for register duplicate check)
    boolean existsByUsername(String username);
}
