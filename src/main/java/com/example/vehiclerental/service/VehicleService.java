package com.example.vehiclerental.service;

import com.example.vehiclerental.model.Vehicle;
import com.example.vehiclerental.repository.VehicleRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehicleService {
    private static final List<Integer> ALLOWED_SIZES = List.of(5, 10, 20);
    private static final List<String> SORT_FIELDS =
            List.of("make", "model", "category", "modelYear", "dailyRate");

    private final VehicleRepository repository;

    public VehicleService(VehicleRepository repository) {
        this.repository = repository;
    }

    public List<String> getCategories() { return repository.findCategories(); }

    public String validateFilters(Double minRate, Double maxRate, Integer year) {
        if (minRate != null && minRate < 0) return "Minimum rate cannot be negative.";
        if (maxRate != null && maxRate < 0) return "Maximum rate cannot be negative.";
        if (minRate != null && maxRate != null && minRate > maxRate)
            return "Minimum rate cannot be greater than maximum rate.";
        if (year != null && (year < 1990 || year > 2030))
            return "Model year must be between 1990 and 2030.";
        return null;
    }

    public Page<Vehicle> search(String keyword, String category, Boolean available,
                                Double minRate, Double maxRate, Integer year,
                                int page, int size, String sortField, String sortDir, java.time.LocalDate start, java.time.LocalDate end) {

        if (keyword != null && keyword.isBlank()) keyword = null;
        if (category != null && category.isBlank()) category = null;

        if (!ALLOWED_SIZES.contains(size)) size = 5;
        if (page < 0) page = 0;
        if (!SORT_FIELDS.contains(sortField)) sortField = "make";

        Sort sort = sortDir.equalsIgnoreCase("asc")
                ? Sort.by(sortField).ascending()
                : Sort.by(sortField).descending();

        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Vehicle> result = repository.search(keyword, category, available,
                minRate, maxRate, year, start, end, pageable);

        if (result.getTotalPages() > 0 && page >= result.getTotalPages()) {
            pageable = PageRequest.of(result.getTotalPages() - 1, size, sort);
            result = repository.search(keyword, category, available,
                    minRate, maxRate, year, start, end, pageable);
        }
        return result;
    }
}