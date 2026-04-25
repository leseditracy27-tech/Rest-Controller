package com.example.crudapp.service;

import com.example.crudapp.dto.UserResponseDto;
import com.example.crudapp.model.User;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class UserMapper {

    public UserResponseDto toDto(User user) {

        return new UserResponseDto(
                user.getId(),
                user.getFirstName(),
                user.getLastName(),
                user.getEmail(),
                user.getAge(),
                user.getRoles().stream()
                        .map(role -> role.getId())
                        .collect(Collectors.toList()),
                user.getRoles().stream()
                        .map(role -> role.getName())
                        .collect(Collectors.toList())
        );
    }

    public List<UserResponseDto> toDtoList(List<User> users) {
        return users.stream().map(this::toDto).toList();
    }
}