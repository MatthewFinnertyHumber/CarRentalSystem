package com.example.vehiclerental.controller;
import com.example.vehiclerental.model.*;
import com.example.vehiclerental.repository.*;
import com.example.vehiclerental.service.BookingService;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import java.time.LocalDate;
import java.util.*;
@RestController
@RequestMapping("/api")
public class RentalApiController {
    private final VehicleRepository vehicles;
    private final BookingRepository bookings;
    private final BookingService service;
    private final JdbcTemplate jdbc;
    public RentalApiController(VehicleRepository vehicles, BookingRepository bookings, BookingService service, JdbcTemplate jdbc) {
        this.vehicles = vehicles; this.bookings = bookings; this.service = service; this.jdbc = jdbc;
    }
    @GetMapping("/vehicles") public List<Vehicle> vehicles() { return vehicles.findAll(); }
    @GetMapping("/bookings") public List<Booking> bookings() { return bookings.findAll(); }
    @GetMapping("/summary") public Map<String,Object> summary() {
        return jdbc.queryForMap("SELECT COUNT(*) AS total, COALESCE(SUM(CASE WHEN available = 1 THEN 1 ELSE 0 END),0) AS available FROM vehicle");
    }
    public record Reservation(int vehicleId, String customerName, LocalDate startDate, LocalDate endDate) {}
    @PostMapping("/bookings") public ResponseEntity<?> reserve(@RequestBody Reservation request) {
        try { return ResponseEntity.status(201).body(service.reserve(request.vehicleId(), request.customerName(), request.startDate(), request.endDate())); }
        catch (IllegalArgumentException e) { return ResponseEntity.badRequest().body(Map.of("error",e.getMessage())); }
        catch (IllegalStateException e) { return ResponseEntity.status(409).body(Map.of("error",e.getMessage())); }
    }
}
