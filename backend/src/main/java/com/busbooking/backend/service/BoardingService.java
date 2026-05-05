package com.busbooking.backend.service;

import com.busbooking.backend.dto.BoardingSequenceDto;
import com.busbooking.backend.entity.Booking;
import com.busbooking.backend.entity.Seat;
import com.busbooking.backend.repository.BookingRepository;
import com.busbooking.backend.repository.SeatRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service
public class BoardingService {

    private final BookingRepository bookingRepository;
    private final SeatRepository seatRepository;

    public BoardingService(BookingRepository bookingRepository, SeatRepository seatRepository) {
        this.bookingRepository = bookingRepository;
        this.seatRepository = seatRepository;
    }

    public List<BoardingSequenceDto> getOptimalBoardingSequence(LocalDate travelDate) {
        List<Booking> bookings = bookingRepository.findByTravelDate(travelDate);

        List<BoardingSequenceDto> result = new ArrayList<>();

        for (Booking booking : bookings) {
            int maxRow = resolveMaxRowNumber(booking.getSeatNumbers());
            result.add(new BoardingSequenceDto(0, booking.getBookingId(), booking.getMobileNumber(), booking.getSeatNumbers(), maxRow));
        }

        result.sort(Comparator.comparingInt(BoardingSequenceDto::getMaxRowNumber).reversed());

        for (int i = 0; i < result.size(); i++) {
            result.get(i).setSequence(i + 1);
        }

        return result;
    }

    private int resolveMaxRowNumber(List<String> seatNumbers) {
        int max = 0;
        for (String seatNumber : seatNumbers) {
            Optional<Seat> seat = seatRepository.findBySeatNumber(seatNumber);
            if (seat.isPresent() && seat.get().getRowNumber() > max) {
                max = seat.get().getRowNumber();
            }
        }
        return max;
    }
}