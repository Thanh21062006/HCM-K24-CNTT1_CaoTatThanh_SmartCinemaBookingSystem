package com.example.hcmk24cntt1_caotatthanh.controller;

import com.example.hcmk24cntt1_caotatthanh.service.BookingService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/staff")
public class StaffController {
    private final BookingService bookingService;

    public StaffController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @GetMapping
    public String lookup(@RequestParam(required = false) String code, Model model) {
        model.addAttribute("code", code);
        if (code != null && !code.isBlank()) {
            model.addAttribute("booking", bookingService.findByCode(code).orElse(null));
        }
        return "staff/lookup";
    }
}
