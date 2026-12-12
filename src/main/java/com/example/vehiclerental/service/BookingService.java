package com.example.vehiclerental.service;

import com.example.vehiclerental.model.Booking;
import com.example.vehiclerental.model.Vehicle;
import com.example.vehiclerental.repository.BookingRepository;
import com.example.vehiclerental.repository.VehicleRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final VehicleRepository vehicleRepository;

    public BookingService(BookingRepository bookingRepository,
                          VehicleRepository vehicleRepository) {
        this.bookingRepository = bookingRepository;
        this.vehicleRepository = vehicleRepository;
    }

    @org.springframework.transaction.annotation.Transactional
    public Booking reserve(int vehicleId, String customerName,
                           LocalDate start, LocalDate end) {
        Vehicle v = vehicleRepository.lockById(vehicleId)
            .orElseThrow(() -> new IllegalArgumentException("Vehicle not found."));
        if (!Boolean.TRUE.equals(v.getAvailable()))
            throw new IllegalStateException("This vehicle is not available for rental.");
        if (customerName == null || customerName.isBlank() || customerName.length() > 255 || start == null || end == null)
            throw new IllegalArgumentException("Enter a valid name and dates.");
        if (start.isBefore(LocalDate.now()))
            throw new IllegalArgumentException("Start date cannot be in the past.");
        if (end.isBefore(start))
            throw new IllegalArgumentException("End date cannot be before start date.");
        if (bookingRepository.existsOverlap(vehicleId, start, end))
            throw new IllegalStateException("Those dates overlap an existing booking.");

        long days = ChronoUnit.DAYS.between(start, end) + 1;
        Booking b = new Booking();
        b.setVehicle(v);
        b.setCustomerName(customerName);
        b.setStartDate(start);
        b.setEndDate(end);
        b.setTotalCost(days * v.getDailyRate());
        return bookingRepository.save(b);
    }

    public Page<Booking> history(int page) {
        return bookingRepository.findAll(
            PageRequest.of(Math.max(0, page), 10, Sort.by("startDate").descending()));
    }
}