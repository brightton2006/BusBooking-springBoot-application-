package com.busbooking.controller;

import com.busbooking.exception.AccessDeniedException;
import com.busbooking.models.User;
import com.busbooking.services.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * AuthController - REST endpoints for login and register.
 * Mirrors original MainApp login/register logic.
 */
@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private AuthService authService;

    /**
     * POST /api/auth/register
     * Body: { "username": "...", "password": "..." }
     * Same as original: saves as USER role.
     */
    @PostMapping("/register")
    public ResponseEntity<Map<String, Object>> register(@RequestBody Map<String, String> body) {
        String username = body.get("username");
        String password = body.get("password");

        authService.register(username, password);

        return ResponseEntity.ok(Map.of(
                "success", true,
                "message", "Registered successfully!"
        ));
    }

    /**
     * POST /api/auth/login
     * Body: { "username": "...", "password": "...", "loginType": "ADMIN" | "USER" }
     * Same as original: validates role match after login.
     */
    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@RequestBody Map<String, String> body) {
        String username  = body.get("username");
        String password  = body.get("password");
        String loginType = body.getOrDefault("loginType", "USER").toUpperCase();

        User user = authService.login(username, password);

        // Role validation - same as original MainApp logic
        if (loginType.equals("ADMIN") && !user.getRole().equalsIgnoreCase("ADMIN")) {
            throw new AccessDeniedException("Access Denied! Not an Admin account.");
        }
        if (loginType.equals("USER") && !user.getRole().equalsIgnoreCase("USER")) {
            throw new AccessDeniedException("Access Denied! Not a User account.");
        }

        return ResponseEntity.ok(Map.of(
                "success",  true,
                "username", user.getUsername(),
                "role",     user.getRole(),
                "message",  "Login successful!"
        ));
    }
}
