package com.LibraryManagementSystem.controller;


import com.LibraryManagementSystem.dto.UserDto;
import com.LibraryManagementSystem.model.User;
import com.LibraryManagementSystem.service.UserService;
import com.LibraryManagementSystem.service.impl.UserServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;


    @GetMapping("/list")
    public ResponseEntity<List<UserDto>>getAllUsers(){
        return ResponseEntity.ok(userService.getAllUsers()
        );
    }

    @GetMapping("/profile")
    public ResponseEntity<User>getUserProfile() throws Exception {
        return ResponseEntity.ok(userService.getCurrentUser()
        );
    }
}
