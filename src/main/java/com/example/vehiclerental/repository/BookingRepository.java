package com.example.vehiclerental.repository;

import com.example.vehiclerental.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDate;

public interface BookingRepository extends JpaRepository<Booking, Integer> {

    boolean existsByVehicleId(int vehicleId);

    @Query("select count(b) > 0 from Booking b " +
           "where b.vehicle.id = :vehicleId " +
           "and b.startDate <= :end and b.endDate >= :start")
    boolean existsOverlap(@Param("vehicleId") int vehicleId,
                          @Param("start") LocalDate start,
                          @Param("end") LocalDate end);
}