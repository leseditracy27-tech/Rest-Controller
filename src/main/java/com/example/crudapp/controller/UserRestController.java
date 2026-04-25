package com.example.crudapp.controller;

import com.example.crudapp.dto.UserCreateDto;
import com.example.crudapp.dto.UserEditDto;
import com.example.crudapp.dto.UserResponseDto;
import com.example.crudapp.service.UserService;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserRestController {

    private final UserService userService;

    public UserRestController(UserService userService) {
        this.userService = userService;
    }

    // ======================
    // GET ALL USERS
    // ======================
    @GetMapping
    public List<UserResponseDto> getAllUsers() {
        return userService.getAllUsers();
    }

    // ======================
    // GET USER BY ID
    // ======================
    @GetMapping("/{id}")
    public UserResponseDto getUserById(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    // ======================
    // CREATE USER
    // ======================
    @PostMapping
    public UserResponseDto createUser(@RequestBody UserCreateDto dto) {
        return userService.createUser(dto);
    }

    // ======================
    // UPDATE USER
    // ======================
    @PutMapping("/{id}")
    public UserResponseDto updateUser(
            @PathVariable Long id,
            @RequestBody UserEditDto dto
    ) {
        return userService.updateUser(id, dto);
    }

    // ======================
    // DELETE USER
    // ======================
    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
    }

    // ======================
    // PAGINATION
    // ======================
    @GetMapping("/page")
    public Page<UserResponseDto> getUsersPaginated(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return userService.getUsersPaginated(page, size);
    }

    // ======================
    // SEARCH
    // ======================
    @GetMapping("/search")
    public Page<UserResponseDto> searchUsers(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return userService.searchUsersPaginated(keyword, page, size);
    }

    // ======================
    // STATS (optional but useful)
    // ======================
    @GetMapping("/count")
    public long countUsers() {
        return userService.countUsers();
    }

    @GetMapping("/count-admins")
    public long countAdmins() {
        return userService.countAdmins();
    }
}