package com.example.hcmk24cntt1_caotatthanh.controller;

import com.example.hcmk24cntt1_caotatthanh.dto.BookingRequest;
import com.example.hcmk24cntt1_caotatthanh.entity.Booking;
import com.example.hcmk24cntt1_caotatthanh.service.BookingService;
import com.example.hcmk24cntt1_caotatthanh.service.ShowtimeService;
import com.example.hcmk24cntt1_caotatthanh.util.SessionUser;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import java.util.Set;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class BookingController {
    private final BookingService bookingService;
    private final ShowtimeService showtimeService;

    public BookingController(BookingService bookingService, ShowtimeService showtimeService) {
        this.bookingService = bookingService;
        this.showtimeService = showtimeService;
    }

    @GetMapping("/booking/{showtimeId}")
    public String seatMap(@PathVariable Long showtimeId, Model model) {
        model.addAttribute("showtime", showtimeService.get(showtimeId));
        model.addAttribute("seats", bookingService.seatsForShowtime(showtimeId));
        model.addAttribute("bookedSeatIds", bookingService.bookedSeatIds(showtimeId));
        model.addAttribute("bookingRequest", new BookingRequest());
        return "customer/booking";
    }

    @PostMapping("/booking/{showtimeId}")
    public String book(@PathVariable Long showtimeId, @Valid @ModelAttribute BookingRequest request,
                       BindingResult result, HttpSession session, RedirectAttributes redirectAttributes) {
        SessionUser current = (SessionUser) session.getAttribute("currentUser");
        if (result.hasErrors()) {
            redirectAttributes.addFlashAttribute("error", "Vui lòng chọn ghế.");
            return "redirect:/booking/" + showtimeId;
        }
        try {
            Booking booking = bookingService.book(current.id(), showtimeId, request.getSeatIds());
            return "redirect:/customer/history?success=" + booking.getBookingCode();
        } catch (IllegalArgumentException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
            return "redirect:/booking/" + showtimeId;
        }
    }

    @GetMapping("/customer/history")
    public String history(HttpSession session, Model model) {
        SessionUser current = (SessionUser) session.getAttribute("currentUser");
        model.addAttribute("bookings", bookingService.history(current.id()));
        return "customer/history";
    }

    @PostMapping("/customer/bookings/{id}/cancel")
    public String cancel(@PathVariable Long id, HttpSession session, RedirectAttributes redirectAttributes) {
        SessionUser current = (SessionUser) session.getAttribute("currentUser");
        try {
            bookingService.cancel(current.id(), id);
            redirectAttributes.addFlashAttribute("message", "Đã hủy vé và giải phóng ghế.");
        } catch (IllegalArgumentException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
        }
        return "redirect:/customer/history";
    }
}
