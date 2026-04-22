package com.animesh.fs_exp_8;

import com.animesh.fs_exp_8.entity.AppUser;
import com.animesh.fs_exp_8.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class FsExp8Application {

    public static void main(String[] args) {
        SpringApplication.run(FsExp8Application.class, args);
    }

    @Bean
    public CommandLineRunner initUsers(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            userRepository.deleteAll(); // Clear old data on restart

            System.out.println("=== SEEDING SECURITY USERS ===");

            AppUser admin = new AppUser();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("password123")); // NEVER store plain text!
            admin.setRole("ADMIN");
            userRepository.save(admin);

            AppUser user = new AppUser();
            user.setUsername("student");
            user.setPassword(passwordEncoder.encode("password123"));
            user.setRole("USER");
            userRepository.save(user);

            System.out.println("Users Created: [admin] and [student]. Password for both is 'password123'");
        };
    }
}