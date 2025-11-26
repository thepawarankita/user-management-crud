package com.example.demo.service;

import com.example.demo.dto.UserDto;
import com.example.demo.entity.User;

import java.util.List;

public interface UserService {
    User getUser(Long id) ;
    List<User> getAllUser();
    User updateUser(Long id, UserDto dto);
    User createUser(UserDto dto);
    void deleteUser(Long id);
}
