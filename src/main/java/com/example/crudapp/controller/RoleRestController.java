package com.example.crudapp.controller;

import com.example.crudapp.dto.RoleDto;
import com.example.crudapp.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/roles")
@RequiredArgsConstructor
public class RoleRestController {

    private final RoleRepository roleRepository;

    @GetMapping
    public List<RoleDto> getRoles() {
        return roleRepository.findAll()
                .stream()
                .map(r -> new RoleDto(r.getId(), r.getName()))
                .collect(Collectors.toList());
    }
}