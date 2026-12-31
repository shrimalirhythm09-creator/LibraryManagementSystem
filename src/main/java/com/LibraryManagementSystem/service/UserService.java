package com.LibraryManagementSystem.service;

import com.LibraryManagementSystem.dto.UserDto;
import com.LibraryManagementSystem.model.User;

import java.util.List;

public interface UserService {

   public User getCurrentUser() throws Exception;
   public List<UserDto> getAllUsers();
   User findById(Long id) throws Exception;
}
