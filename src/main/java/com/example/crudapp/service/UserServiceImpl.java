package com.example.crudapp.service;

import com.example.crudapp.dto.UserCreateDto;
import com.example.crudapp.dto.UserEditDto;
import com.example.crudapp.dto.UserResponseDto;
import com.example.crudapp.model.User;
import com.example.crudapp.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;

    public UserServiceImpl(UserRepository userRepository,
                           PasswordEncoder passwordEncoder,
                           UserMapper userMapper) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.userMapper = userMapper;
    }

    // ======================
    // BASIC CRUD
    // ======================

    @Override
    public List<UserResponseDto> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(userMapper::toDto)
                .toList();
    }

    @Override
    public User login(String email, String password) {
        return null;
    }

    @Override
    public UserResponseDto getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return userMapper.toDto(user);
    }

    @Override
    public UserResponseDto createUser(UserCreateDto dto) {

        User user = new User();

        user.setFirstName(dto.getFirstName());
        user.setLastName(dto.getLastName());
        user.setEmail(dto.getEmail());
        user.setAge(dto.getAge());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));

        User saved = userRepository.save(user);

        return userMapper.toDto(saved);
    }

    @Override
    public UserResponseDto updateUser(Long id, UserEditDto dto) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setFirstName(dto.getFirstName());
        user.setLastName(dto.getLastName());

        User updated = userRepository.save(user);

        return userMapper.toDto(updated);
    }

    @Override
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    // ======================
    // PAGINATION
    // ======================

    @Override
    public Page<UserResponseDto> getUsersPaginated(int page, int size) {
        return userRepository.findAll(PageRequest.of(page, size))
                .map(userMapper::toDto);
    }

    @Override
    public Page<User> searchUsersPaginated(String keyword, int page) {
        return null;
    }

    @Override
    public Page<UserResponseDto> searchUsersPaginated(String keyword, int page, int size) {
        return userRepository
                .findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(
                        keyword,
                        keyword,
                        PageRequest.of(page, size)
                )
                .map(userMapper::toDto);
    }

    // ======================
    // STATS
    // ======================

    @Override
    public long countUsers() {
        return userRepository.count();
    }

    @Override
    public long countAdmins() {
        return userRepository.countByRoles_Name("ADMIN");
    }

    // ======================
    // AUTH SUPPORT (USED BY SECURITY ONLY)
    // ======================

    @Override
    public User findByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found with email: " + email));
    }
}