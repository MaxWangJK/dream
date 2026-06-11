package com.tradeflow.config;

import com.tradeflow.user.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class SeedDataConfig {
    @Bean CommandLineRunner seedBoss(UserRepository users, PasswordEncoder encoder) {
        return args -> {
            if (users.findByUsernameAndDeletedFalse("max").isEmpty()) {
                User u = new User();
                u.setUsername("max"); u.setName("Max"); u.setRole(RoleName.BOSS); u.setPasswordHash(encoder.encode("123456"));
                users.save(u);
            }
        };
    }
}
