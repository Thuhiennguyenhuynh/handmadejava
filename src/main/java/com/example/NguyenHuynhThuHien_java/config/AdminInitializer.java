package com.example.NguyenHuynhThuHien_java.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.example.NguyenHuynhThuHien_java.entity.User;
import com.example.NguyenHuynhThuHien_java.repository.UserRepository;

@Component
public class AdminInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AdminInitializer(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        if (userRepository.findByUsername("admin").isEmpty()) {
            User admin = new User(); 
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setRole("ADMIN");
            admin.setEmail("admin@store.com");
            admin.setAddress("Head Office");
            admin.setPhoneNumber("0000000000");

            userRepository.save(admin);
            System.out.println("Default admin created: username=admin, password=admin123");
        } else {
            System.out.println("Admin account already exists.");
        }
    }
}
