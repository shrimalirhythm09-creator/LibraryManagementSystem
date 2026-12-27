package com.LibraryManagementSystem.service.impl;

import com.LibraryManagementSystem.config.JwtProvider;
import com.LibraryManagementSystem.domain.UserRole;
import com.LibraryManagementSystem.dto.UserDto;
import com.LibraryManagementSystem.exception.UserException;
import com.LibraryManagementSystem.mapper.UserMapper;
import com.LibraryManagementSystem.model.PasswordResetToken;
import com.LibraryManagementSystem.model.User;
import com.LibraryManagementSystem.repositary.PasswordResetTokenRepositary;
import com.LibraryManagementSystem.repositary.UserRepositary;
import com.LibraryManagementSystem.response.AuthResponse;
import com.LibraryManagementSystem.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepositary userRepositary;
    private final PasswordEncoder passwordEncoder;
    private final JwtProvider jwtProvider;
    private final AuthenticationManager authenticationManager;
    private final PasswordResetTokenRepositary passwordResetTokenRepositary;
    private final EmailServiceImpl emailServiceImpl;

    @Override
    public AuthResponse login(String username, String password) {
     Authentication authentication = authenticate(username,password);

     SecurityContextHolder.getContext().setAuthentication(authentication);
       String token = jwtProvider.genrateToken(authentication);


        User user = userRepositary.findByEmail(username);

        user.setLastLogin(LocalDateTime.now());
        userRepositary.save(user);

        AuthResponse response = new AuthResponse();
        response.setTitle("Login Success");
        response.setMessage("Welcome Back " + username);
        response.setJwt(token);
        response.setUser(UserMapper.toDto(user));

        return response;

    }

        private Authentication authenticate(String username, String password) {

            return authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(username, password)
            );
        }

    @Override
    public AuthResponse signUp(UserDto req) throws UserException {
        User user = userRepositary.findByEmail(req.getEmail());

        if (user != null){
            throw new UserException("Email Id already  registered");
        }
        User createdUser = new User();
        createdUser.setEmail(req.getEmail());
        createdUser.setPassword(passwordEncoder.encode(req.getPassword()));
        createdUser.setPhoneNumber(req.getPhoneNumber());
        createdUser.setFullName(req.getFullName());
        createdUser.setLastLogin(LocalDateTime.now());
        createdUser.setRole(UserRole.USER);


        User savedUser = userRepositary.save(createdUser);

        Authentication authentication = new UsernamePasswordAuthenticationToken(
                savedUser.getEmail(),savedUser.getPassword());
        SecurityContextHolder.getContext().setAuthentication(authentication);
        String jwt  = jwtProvider.genrateToken(authentication);
        AuthResponse response = new AuthResponse();
        response.setJwt(jwt);
        response.setTitle("Welcome " + createdUser.getFullName());
        response.setMessage("Register success");
        response.setUser(UserMapper.toDto(savedUser));

        return response;

    }

    @Transactional
    public void createPasswordResetToken(String email) throws UserException {
        String frontendUrl = "http://localhost:5173";
       User user = userRepositary.findByEmail(email);

       if (user == null){
           throw new UserException("user not found  with the given email");
       }
       String token = UUID.randomUUID().toString();
        PasswordResetToken resetToken = PasswordResetToken.builder()
                .token(token)
                .user(user)
                .expiryDate(LocalDateTime.now().plusMinutes(5))
                .build();

        passwordResetTokenRepositary.save(resetToken);
        String resetLink = frontendUrl + token;
        String subject = "Password Reset Request";
        String body = "You requested  to reset your password. Use this link (valid 5 minutes)";

          emailServiceImpl.sendEmail(user.getEmail(),subject,body);


        
    }

    @Transactional
    @Override
    public void resetPassword(String token, String newPassword) throws Exception {

        PasswordResetToken resetToken = passwordResetTokenRepositary.findByToken(token)
                .orElseThrow(()
                -> new Exception("token not valid")
                );
        if (resetToken.isExpired()){
            passwordResetTokenRepositary.delete(resetToken);
            throw new Exception("token expired");
        }

        User user =  resetToken.getUser();
        user.setPassword(passwordEncoder.encode(newPassword));
        userRepositary.save(user);
        passwordResetTokenRepositary.delete(resetToken);

    }
}
