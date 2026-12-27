package com.LibraryManagementSystem.service.impl;


import com.LibraryManagementSystem.domain.UserRole;
import com.LibraryManagementSystem.model.User;
import com.LibraryManagementSystem.repositary.UserRepositary;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializationComponent implements CommandLineRunner {

    private final UserRepositary userRepositary;
    private final PasswordEncoder passwordEncoder;


    public void run(String... args){
        initalizeAdminUser();
    }

    private void initalizeAdminUser(){
        String adminEmail = "rhythmshrimali77@gmail.com";
        String adminPassword = "rhythm123";

        if (userRepositary.findByEmail(adminEmail)==null){
            User user = User.builder()
                    .password(passwordEncoder.encode(adminPassword))
                    .email(adminEmail)
                    .role(UserRole.ADMIN)
                    .build();

            userRepositary.save(user);
        }
    }
}
