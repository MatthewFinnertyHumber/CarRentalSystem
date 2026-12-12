package com.example.vehiclerental.controller;
import com.example.vehiclerental.model.Vehicle;
import com.example.vehiclerental.repository.*;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.transaction.annotation.Transactional;
@Controller
@RequestMapping("/admin")
public class AdminController {
    private final VehicleRepository vehicles;
    private final BookingRepository bookings;
    public AdminController(VehicleRepository vehicles, BookingRepository bookings) {
        this.vehicles = vehicles; this.bookings = bookings;
    }
    @GetMapping
    public String list(Model model) {
        model.addAttribute("vehicles", vehicles.findAll()); return "admin";
    }
    @GetMapping("/new")
    public String add(Model model) {
        Vehicle v = new Vehicle(); v.setAvailable(true);
        model.addAttribute("vehicle", v); return "vehicle-form";
    }
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable int id, Model model) {
        model.addAttribute("vehicle", vehicles.findById(id).orElseThrow()); return "vehicle-form";
    }
    @PostMapping("/save")
    @Transactional
    public String save(@Valid @ModelAttribute Vehicle vehicle, BindingResult result) {
        if (result.hasErrors()) return "vehicle-form";
        if (vehicle.getId() != 0) vehicles.lockById(vehicle.getId()).orElseThrow();
        vehicles.save(vehicle); return "redirect:/admin";
    }
    @PostMapping("/delete/{id}")
    @Transactional
    public String delete(@PathVariable int id, RedirectAttributes flash) {
        vehicles.lockById(id).orElseThrow();
        if (bookings.existsByVehicleId(id)) flash.addFlashAttribute("error", "Cannot delete a vehicle with rental history. Edit its availability instead.");
        else vehicles.deleteById(id);
        return "redirect:/admin";
    }
}
