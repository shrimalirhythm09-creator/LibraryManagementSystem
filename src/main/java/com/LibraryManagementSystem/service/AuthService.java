package com.LibraryManagementSystem.service;

import com.LibraryManagementSystem.dto.UserDto;
import com.LibraryManagementSystem.exception.UserException;
import com.LibraryManagementSystem.response.AuthResponse;

public interface AuthService {

    AuthResponse login(String username,String password);
    AuthResponse signUp(UserDto req) throws UserException;

    void createPasswordResetToken(String email);
    void resetPassword(String token,String  newPassword);
}
