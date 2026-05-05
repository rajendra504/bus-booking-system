package com.busbooking.backend.repository;

import com.busbooking.backend.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, String> {

    List<Booking> findByTravelDate(LocalDate travelDate);

    List<Booking> findByMobileNumberAndTravelDate(String mobileNumber, LocalDate travelDate);

    @Query("SELECT bs FROM Booking b JOIN b.seatNumbers bs WHERE b.travelDate = :travelDate")
    List<String> findBookedSeatsByTravelDate(@Param("travelDate") LocalDate travelDate);
}