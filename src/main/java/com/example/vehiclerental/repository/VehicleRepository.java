package com.example.vehiclerental.repository;

import com.example.vehiclerental.model.Vehicle;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;


public interface VehicleRepository extends JpaRepository<Vehicle, Integer>{


    @Query("SELECT v FROM Vehicle v WHERE " +
            "(:keyword IS NULL OR LOWER(v.make) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
            "    OR LOWER(v.model) LIKE LOWER(CONCAT('%', :keyword, '%'))) " +
            "AND (:category IS NULL OR v.category = :category) " +
            "AND (:available IS NULL OR v.available = :available) " +
            "AND (:minRate IS NULL OR v.dailyRate >= :minRate) " +
            "AND (:maxRate IS NULL OR v.dailyRate <= :maxRate) " +
            "AND (:modelYear IS NULL OR v.modelYear = :modelYear)")

    Page<Vehicle> search(@Param("keyword") String keyword,
                         @Param("category") String category,
                         @Param("available") Boolean available,
                         @Param("minRate") Double minRate,
                         @Param("maxRate") Double maxRate,
                         @Param("modelYear") Integer modelYear,
                         Pageable pageable);
    @Query("SELECT DISTINCT v.category FROM Vehicle v ORDER BY v.category")
    List<String> findCategories();
}




