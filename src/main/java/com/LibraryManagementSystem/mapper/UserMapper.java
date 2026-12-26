package com.LibraryManagementSystem.mapper;

import com.LibraryManagementSystem.dto.UserDto;
import com.LibraryManagementSystem.model.User;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class UserMapper {

    public static UserDto toDto(User user) {
        UserDto userDto = new UserDto();
        userDto.setId(user.getId());
        userDto.setEmail(user.getEmail());
        userDto.setFullName(user.getFullName());
        userDto.setLastLogin(user.getLastLogin());
        userDto.setPhoneNumber(user.getPhoneNumber());
        userDto.setRole(user.getRole());


        return userDto;

    }

    public static List<UserDto> toDtoList(List<User> users){
        return users.stream()
                .map(UserMapper::toDto)
                .collect(Collectors.toList());
    }


    public static Set<UserDto> toDtoSet(Set<User> users){
        return users.stream()
                .map(UserMapper::toDto)
                .collect(Collectors.toSet());
    }

    public static User toEntity(UserDto userDto){

        User createdUSer = new User();
        createdUSer.setEmail(userDto.getEmail());
        createdUSer.setPassword(userDto.getPassword());
        createdUSer.setCreatedAt(LocalDateTime.now());
        createdUSer.setPhoneNumber(userDto.getPhoneNumber());
        createdUSer.setFullName(userDto.getFullName());
        createdUSer.setRole(userDto.getRole());


        return createdUSer;
    }
}


