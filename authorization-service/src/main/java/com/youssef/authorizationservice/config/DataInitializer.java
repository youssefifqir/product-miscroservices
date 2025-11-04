package com.youssef.authorizationservice.config;

import com.youssef.authorizationservice.domain.User;
import com.youssef.authorizationservice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;

    @Override
    public void run(String... args) throws Exception {
        // Check if users already exist
        if (userRepository.count() == 0) {
            log.info("Initializing default users...");

            // Admin user
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword("admin123");
            admin.setRole("ADMIN");
            userRepository.save(admin);

            // Regular user
            User user = new User();
            user.setUsername("user");
            user.setPassword("user123");
            user.setRole("USER");
            userRepository.save(user);

            log.info("Default users created:");
            log.info("  - Admin: username=admin, password=admin123, role=ADMIN");
            log.info("  - User: username=user, password=user123, role=USER");
        } else {
            log.info("Users already exist. Skipping initialization.");
        }
    }
}