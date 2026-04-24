package com.busbooking.services;

import com.busbooking.exception.InvalidCredentialsException;
import com.busbooking.exception.UserAlreadyExistsException;
import com.busbooking.models.User;
import com.busbooking.repository.UserRepository;
import com.busbooking.utils.Validator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * AuthService - same register/login logic as original AuthService.java.
 * Now uses JPA (SQLite) instead of FileUtil (users.txt).
 */
@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    /**
     * Login - same logic as original: match username + password, return User.
     */
    public User login(String username, String password) {
        if (!Validator.isNotEmpty(username) || !Validator.isNotEmpty(password)) {
            throw new InvalidCredentialsException();
        }
        return userRepository.findByUsernameAndPassword(username, password)
                .orElseThrow(InvalidCredentialsException::new);
    }

    /**
     * Register - same logic as original: save as USER role.
     * Added duplicate check (was implicit via file in original).
     */
    public void register(String username, String password) {
        if (!Validator.isValidUsername(username)) {
            throw new IllegalArgumentException("Invalid username. Use 3+ alphanumeric characters.");
        }
        if (!Validator.isValidPassword(password)) {
            throw new IllegalArgumentException("Invalid password. Minimum 4 characters.");
        }
        if (userRepository.existsByUsername(username)) {
            throw new UserAlreadyExistsException(username);
        }
        userRepository.save(new User(username, password, "USER"));
    }
}
