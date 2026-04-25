package com.example.crudapp.controller;

import com.example.crudapp.model.User;
import com.example.crudapp.service.UserService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.security.core.userdetails.UserDetails;

@Controller
@RequestMapping("/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public String userHome(Model model,
                           @AuthenticationPrincipal UserDetails userDetails) {

        // ✅ FIX 1: prevent crash if not logged in
        if (userDetails == null) {
            return "redirect:/login.html";
        }

        // ✅ FIX 2: safe email handling
        String email = userDetails.getUsername().toLowerCase();

        User user = userService.findByEmail(email);

        model.addAttribute("user", user);

        return "user";
    }
}