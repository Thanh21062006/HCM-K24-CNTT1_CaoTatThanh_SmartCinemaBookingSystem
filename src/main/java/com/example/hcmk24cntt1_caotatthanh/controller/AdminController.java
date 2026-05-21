package com.example.hcmk24cntt1_caotatthanh.controller;

import com.example.hcmk24cntt1_caotatthanh.dto.MovieForm;
import com.example.hcmk24cntt1_caotatthanh.dto.ShowtimeForm;
import com.example.hcmk24cntt1_caotatthanh.entity.MovieStatus;
import com.example.hcmk24cntt1_caotatthanh.repository.RoomRepository;
import com.example.hcmk24cntt1_caotatthanh.service.MovieService;
import com.example.hcmk24cntt1_caotatthanh.service.ReportService;
import com.example.hcmk24cntt1_caotatthanh.service.ShowtimeService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin")
public class AdminController {
    private final MovieService movieService;
    private final ShowtimeService showtimeService;
    private final RoomRepository roomRepository;
    private final ReportService reportService;

    public AdminController(MovieService movieService, ShowtimeService showtimeService, RoomRepository roomRepository, ReportService reportService) {
        this.movieService = movieService;
        this.showtimeService = showtimeService;
        this.roomRepository = roomRepository;
        this.reportService = reportService;
    }

    @GetMapping
    public String dashboard(Model model) {
        model.addAttribute("totalRevenue", reportService.totalRevenue());
        model.addAttribute("topMovies", reportService.topMovies());
        return "admin/dashboard";
    }

    @GetMapping("/movies")
    public String movies(Model model) {
        model.addAttribute("movies", movieService.allMovies());
        return "admin/movies";
    }

    @GetMapping("/movies/new")
    public String newMovie(Model model) {
        movieFormOptions(model, new MovieForm());
        return "admin/movie-form";
    }

    @GetMapping("/movies/{id}/edit")
    public String editMovie(@PathVariable Long id, Model model) {
        movieFormOptions(model, movieService.toForm(movieService.get(id)));
        return "admin/movie-form";
    }

    @PostMapping("/movies")
    public String saveMovie(@Valid @ModelAttribute MovieForm movieForm, BindingResult result, Model model, RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            movieFormOptions(model, movieForm);
            return "admin/movie-form";
        }
        movieService.save(movieForm);
        redirectAttributes.addFlashAttribute("message", "Đã lưu phim.");
        return "redirect:/admin/movies";
    }

    @PostMapping("/movies/{id}/delete")
    public String deleteMovie(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        movieService.delete(id);
        redirectAttributes.addFlashAttribute("message", "Đã xóa phim.");
        return "redirect:/admin/movies";
    }

    @GetMapping("/showtimes")
    public String showtimes(Model model) {
        model.addAttribute("showtimes", showtimeService.allDetailed());
        return "admin/showtimes";
    }

    @GetMapping("/showtimes/new")
    public String newShowtime(Model model) {
        showtimeOptions(model, new ShowtimeForm());
        return "admin/showtime-form";
    }

    @GetMapping("/showtimes/{id}/edit")
    public String editShowtime(@PathVariable Long id, Model model) {
        showtimeOptions(model, showtimeService.toForm(showtimeService.get(id)));
        return "admin/showtime-form";
    }

    @PostMapping("/showtimes")
    public String saveShowtime(@Valid @ModelAttribute ShowtimeForm showtimeForm, BindingResult result, Model model, RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            showtimeOptions(model, showtimeForm);
            return "admin/showtime-form";
        }
        try {
            showtimeService.save(showtimeForm);
            redirectAttributes.addFlashAttribute("message", "Đã lưu suất chiếu.");
            return "redirect:/admin/showtimes";
        } catch (IllegalArgumentException ex) {
            model.addAttribute("error", ex.getMessage());
            showtimeOptions(model, showtimeForm);
            return "admin/showtime-form";
        }
    }

    @PostMapping("/showtimes/{id}/cancel")
    public String cancelShowtime(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        showtimeService.cancel(id);
        redirectAttributes.addFlashAttribute("message", "Đã hủy suất chiếu.");
        return "redirect:/admin/showtimes";
    }

    private void movieFormOptions(Model model, MovieForm form) {
        model.addAttribute("movieForm", form);
        model.addAttribute("genres", movieService.genres());
        model.addAttribute("statuses", MovieStatus.values());
    }

    private void showtimeOptions(Model model, ShowtimeForm form) {
        model.addAttribute("showtimeForm", form);
        model.addAttribute("movies", movieService.allMovies());
        model.addAttribute("rooms", roomRepository.findAll());
    }
}
