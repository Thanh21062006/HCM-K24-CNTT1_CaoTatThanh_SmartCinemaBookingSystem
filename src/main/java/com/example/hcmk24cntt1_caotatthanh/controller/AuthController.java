package com.example.hcmk24cntt1_caotatthanh.controller;

import com.example.hcmk24cntt1_caotatthanh.dto.LoginRequest;
import com.example.hcmk24cntt1_caotatthanh.dto.RegisterRequest;
import com.example.hcmk24cntt1_caotatthanh.entity.Role;
import com.example.hcmk24cntt1_caotatthanh.service.AuthService;
import com.example.hcmk24cntt1_caotatthanh.util.SessionUser;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @GetMapping("/login")
    public String loginForm(Model model) {
        model.addAttribute("loginRequest", new LoginRequest());
        return "auth/login";
    }

    @PostMapping("/login")
    public String login(@Valid @ModelAttribute LoginRequest request, BindingResult result, HttpSession session, Model model) {
        if (result.hasErrors()) return "auth/login";
        try {
            SessionUser user = authService.login(request.getUsername(), request.getPassword());
            session.setAttribute("currentUser", user);
            if (user.role() == Role.ADMIN) return "redirect:/admin";
            if (user.role() == Role.STAFF) return "redirect:/staff";
            return "redirect:/";
        } catch (IllegalArgumentException ex) {
            model.addAttribute("error", ex.getMessage());
            return "auth/login";
        }
    }

    @GetMapping("/register")
    public String registerForm(Model model) {
        model.addAttribute("registerRequest", new RegisterRequest());
        return "auth/register";
    }

    @PostMapping("/register")
    public String register(@Valid @ModelAttribute RegisterRequest request, BindingResult result, Model model) {
        if (result.hasErrors()) return "auth/register";
        try {
            authService.register(request);
            return "redirect:/login?registered";
        } catch (IllegalArgumentException ex) {
            model.addAttribute("error", ex.getMessage());
            return "auth/register";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
