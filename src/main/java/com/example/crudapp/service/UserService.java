package com.example.crudapp.service;

import com.example.crudapp.dto.UserCreateDto;
import com.example.crudapp.dto.UserEditDto;
import com.example.crudapp.dto.UserResponseDto;
import com.example.crudapp.model.User;
import org.springframework.data.domain.Page;

import java.util.List;

public interface UserService {

    List<UserResponseDto> getAllUsers();

    User login(String email, String password);

    UserResponseDto getUserById(Long id);

    UserResponseDto createUser(UserCreateDto dto);

    UserResponseDto updateUser(Long id, UserEditDto dto);

    void deleteUser(Long id);

    Page<UserResponseDto> getUsersPaginated(int page, int size);

    Page<User> searchUsersPaginated(String keyword, int page);

    Page<UserResponseDto> searchUsersPaginated(String keyword, int page, int size);

    long countUsers();

    long countAdmins();

    User findByEmail(String email);
}