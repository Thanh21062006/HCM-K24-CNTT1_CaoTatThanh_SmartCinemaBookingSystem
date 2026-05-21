package com.example.hcmk24cntt1_caotatthanh.controller;

import com.example.hcmk24cntt1_caotatthanh.service.ShowtimeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    private final ShowtimeService showtimeService;

    public HomeController(ShowtimeService showtimeService) {
        this.showtimeService = showtimeService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("showtimes", showtimeService.visible());
        return "index";
    }
}
