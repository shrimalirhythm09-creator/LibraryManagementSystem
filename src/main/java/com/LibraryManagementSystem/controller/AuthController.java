package com.LibraryManagementSystem.controller;

import com.LibraryManagementSystem.dto.UserDto;
import com.LibraryManagementSystem.exception.UserException;
import com.LibraryManagementSystem.request.ForgotPasswordRequest;
import com.LibraryManagementSystem.request.LoginRequest;
import com.LibraryManagementSystem.request.ResetPasswordRequest;
import com.LibraryManagementSystem.response.ApiResponse;
import com.LibraryManagementSystem.response.AuthResponse;
import com.LibraryManagementSystem.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {

    private final AuthService  authService;

    @PostMapping("/signup")
    public ResponseEntity<AuthResponse> singUpHandler(
            @RequestBody @Valid UserDto userDto) throws UserException {
        AuthResponse response = authService.signUp(userDto);
        return ResponseEntity.ok(response);
    }


    @PostMapping("/login")
    public ResponseEntity<AuthResponse> loginUser(
            @RequestBody @Valid LoginRequest loginRequest) throws UserException {
        AuthResponse response = authService.login(loginRequest.getUsername(),loginRequest.getPassword());
        return ResponseEntity.ok(response);

    }

    @PostMapping("/forgot-password")
    public ResponseEntity<ApiResponse> forgotPassword(
            @RequestBody ForgotPasswordRequest request
    )throws  UserException{

        authService.createPasswordResetToken(request.getEmail());

        ApiResponse apiResponse = new ApiResponse(
                "A  reset link was sent to your email",true
        );
        return ResponseEntity.ok(apiResponse);
    }

    @PostMapping("/reset-password")
    public ResponseEntity<ApiResponse> resetPassword(
            @RequestBody ResetPasswordRequest request
    ) throws UserException, Exception {

        authService.resetPassword(request.getToken(),request.getPassword());
        ApiResponse apiResponse = new ApiResponse(
                "Password reset Successfully",true
        );
        return ResponseEntity.ok(apiResponse);
    }





}
