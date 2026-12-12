package com.example.vehiclerental.controller;

import com.example.vehiclerental.model.Booking;
import com.example.vehiclerental.repository.VehicleRepository;
import com.example.vehiclerental.service.BookingService;
import org.springframework.data.domain.Page;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.time.LocalDate;

@Controller
@RequestMapping("/bookings")
public class BookingController {

    private final BookingService bookingService;
    private final VehicleRepository vehicleRepository;

    public BookingController(BookingService bookingService,
                             VehicleRepository vehicleRepository) {
        this.bookingService = bookingService;
        this.vehicleRepository = vehicleRepository;
    }

    @GetMapping("/new")
    public String form(@RequestParam int vehicleId, Model model) {
        model.addAttribute("vehicle", vehicleRepository.findById(vehicleId).orElseThrow());
        return "booking-form";
    }

    @PostMapping
    public String create(@RequestParam int vehicleId,
                         @RequestParam String customerName,
                         @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
                         @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
                         RedirectAttributes ra) {
        try {
            bookingService.reserve(vehicleId, customerName, startDate, endDate);
            ra.addFlashAttribute("success", "Booking confirmed!");
            return "redirect:/bookings";
        } catch (IllegalArgumentException | IllegalStateException e) {
            ra.addFlashAttribute("error", e.getMessage());
            return "redirect:/bookings/new?vehicleId=" + vehicleId;
        }
    }

    @GetMapping
    public String history(@RequestParam(defaultValue = "0") int page, Model model) {
        Page<Booking> p = bookingService.history(page);
        model.addAttribute("bookings", p);
        return "bookings";
    }
}