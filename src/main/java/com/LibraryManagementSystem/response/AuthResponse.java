package com.LibraryManagementSystem.response;

import com.LibraryManagementSystem.dto.UserDto;
import com.LibraryManagementSystem.model.User;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class AuthResponse {

    private String jwt;
    private String message;
    private String title;
    private UserDto user;
}
