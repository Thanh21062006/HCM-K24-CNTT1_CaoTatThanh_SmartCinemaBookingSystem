package com.example.hcmk24cntt1_caotatthanh.controller;

import com.example.hcmk24cntt1_caotatthanh.dto.ProfileRequest;
import com.example.hcmk24cntt1_caotatthanh.entity.User;
import com.example.hcmk24cntt1_caotatthanh.service.ProfileService;
import com.example.hcmk24cntt1_caotatthanh.util.SessionUser;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/profile")
public class ProfileController {
    private final ProfileService profileService;

    public ProfileController(ProfileService profileService) {
        this.profileService = profileService;
    }

    @GetMapping
    public String profile(HttpSession session, Model model) {
        SessionUser current = (SessionUser) session.getAttribute("currentUser");
        User user = profileService.getUser(current.id());
        ProfileRequest request = new ProfileRequest();
        if (user.getProfile() != null) {
            request.setFullName(user.getProfile().getFullName());
            request.setPhone(user.getProfile().getPhone());
            request.setAddress(user.getProfile().getAddress());
            request.setAvatar(user.getProfile().getAvatar());
        }
        model.addAttribute("user", user);
        model.addAttribute("profileRequest", request);
        return "profile";
    }

    @PostMapping
    public String update(@Valid @ModelAttribute ProfileRequest request, BindingResult result, HttpSession session, Model model) {
        if (result.hasErrors()) return profile(session, model);
        SessionUser current = (SessionUser) session.getAttribute("currentUser");
        profileService.update(current.id(), request);
        return "redirect:/profile?saved";
    }
}
