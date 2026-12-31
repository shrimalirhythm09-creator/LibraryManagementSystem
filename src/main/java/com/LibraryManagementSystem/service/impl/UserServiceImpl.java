package com.LibraryManagementSystem.service.impl;

import com.LibraryManagementSystem.dto.UserDto;
import com.LibraryManagementSystem.mapper.UserMapper;
import com.LibraryManagementSystem.model.User;
import com.LibraryManagementSystem.repositary.UserRepositary;
import com.LibraryManagementSystem.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor

public class UserServiceImpl implements UserService {

    private final UserRepositary userRepositary;


    @Override
    public User getCurrentUser() throws Exception {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepositary.findByEmail(email);
        if (user == null){
            throw  new Exception("user not found");
        }
        return user;
    }

    @Override
    public List<UserDto> getAllUsers() {
        List<User> users = userRepositary.findAll();

        return users.stream()
                .map(UserMapper :: toDto)
                .collect(Collectors.toList());
    }

    @Override
    public User findById(Long id) throws Exception {
        return userRepositary.findById(id).orElseThrow
                (()->new Exception("user not found with given id"));
    }
}
