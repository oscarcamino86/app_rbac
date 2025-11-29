package com.example.rbac.controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AuthController {

    @GetMapping("/login")
    public String login(Authentication auth, Model model) {
        // If already authenticated, optionally redirect to matriculas
        if (auth != null && auth.isAuthenticated()) {
            return "redirect:/matriculas";
        }
        return "login";
    }
}
