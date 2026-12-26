package com.LibraryManagementSystem.service.impl;

import com.LibraryManagementSystem.model.User;
import com.LibraryManagementSystem.repositary.UserRepositary;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Collections;

@Service
@RequiredArgsConstructor
public  class CustomUserServiceImpl implements UserDetailsService {

    private final UserRepositary userRepositary;

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {
        User user = userRepositary.findByEmail(username);

        if (user == null){
            throw  new UsernameNotFoundException("user not Exist with  user : "+username);
        }

        GrantedAuthority authority = new SimpleGrantedAuthority(user.getRole().toString());
        Collection< ? extends GrantedAuthority> authorityCollections = Collections.singleton(authority);

        return new org.springframework.security.core.userdetails.User(
                user.getEmail(),user.getPassword(),authorityCollections
        );
    }
}
