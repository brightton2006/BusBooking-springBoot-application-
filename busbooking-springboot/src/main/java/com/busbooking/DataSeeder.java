package com.busbooking;

import com.busbooking.models.User;
import com.busbooking.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * DataSeeder - seeds default admin on first run.
 * Original project had admin credentials in users.txt.
 */
@Component
public class DataSeeder implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Override
    public void run(String... args) {
        // Seed default admin if not present
        if (!userRepository.existsByUsername("admin")) {
            userRepository.save(new User("admin", "admin123", "ADMIN"));
            System.out.println("✅ Default admin seeded: admin / admin123");
        }
    }
}
