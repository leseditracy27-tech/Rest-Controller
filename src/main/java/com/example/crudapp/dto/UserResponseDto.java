package com.example.crudapp.dto;

import java.util.List;

public class UserResponseDto {

    private final Long id;
    private final String firstName;
    private final String lastName;
    private final String email;
    private final Integer age;

    private final List<Long> roleIds;
    private final List<String> roles;

    public UserResponseDto(Long id,
                           String firstName,
                           String lastName,
                           String email,
                           Integer age,
                           List<Long> roleIds,
                           List<String> roles) {

        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.age = age;

        this.roleIds = (roleIds == null) ? List.of() : roleIds;
        this.roles = (roles == null) ? List.of() : roles;
    }

    public Long getId() { return id; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getEmail() { return email; }
    public Integer getAge() { return age; }
    public List<Long> getRoleIds() { return roleIds; }
    public List<String> getRoles() { return roles; }

    // Clean display helper
    public String getSimpleRoles() {
        if (roles == null || roles.isEmpty()) return "";

        return String.join(" ", roles)
                .replace("ROLE_", "");
    }
}