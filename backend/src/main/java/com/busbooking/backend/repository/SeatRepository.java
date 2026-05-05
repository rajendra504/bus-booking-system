package com.busbooking.backend.repository;

import com.busbooking.backend.entity.Seat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SeatRepository extends JpaRepository<Seat, String> {

    Optional<Seat> findBySeatNumber(String seatNumber);
}