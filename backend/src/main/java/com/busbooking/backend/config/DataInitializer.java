package com.busbooking.backend.config;

import com.busbooking.backend.entity.Seat;
import com.busbooking.backend.repository.SeatRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private final SeatRepository seatRepository;

    public DataInitializer(SeatRepository seatRepository) {
        this.seatRepository = seatRepository;
    }

    @Override
    public void run(String... args) {
        List<Seat> seats = new ArrayList<>();
        String[] columns = {"A", "B", "C", "D"};

        for (String column : columns) {
            for (int row = 1; row <= 15; row++) {
                String seatNumber = column + row;
                seats.add(new Seat(seatNumber, row, column));
            }
        }

        seatRepository.saveAll(seats);
    }
}