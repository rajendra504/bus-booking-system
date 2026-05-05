package com.busbooking.backend.service;

import com.busbooking.backend.dto.BookingRequestDto;
import com.busbooking.backend.dto.BookingResponseDto;
import com.busbooking.backend.entity.Booking;
import com.busbooking.backend.exception.InvalidSeatException;
import com.busbooking.backend.exception.SeatAlreadyBookedException;
import com.busbooking.backend.exception.SeatLimitExceededException;
import com.busbooking.backend.repository.BookingRepository;
import com.busbooking.backend.repository.SeatRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class BookingService {

    private static final int MAX_SEATS_PER_MOBILE_PER_DAY = 6;

    private final BookingRepository bookingRepository;
    private final SeatRepository seatRepository;

    public BookingService(BookingRepository bookingRepository, SeatRepository seatRepository) {
        this.bookingRepository = bookingRepository;
        this.seatRepository = seatRepository;
    }

    @Transactional
    public BookingResponseDto createBooking(BookingRequestDto request) {
        validateSeatsExist(request.getSeatNumbers());
        validateSeatsNotAlreadyBooked(request.getSeatNumbers(), request.getTravelDate());
        validateMobileSeatLimit(request.getMobileNumber(), request.getTravelDate(), request.getSeatNumbers().size());

        Booking booking = new Booking(
                request.getTravelDate(),
                request.getMobileNumber(),
                request.getSeatNumbers()
        );

        Booking saved = bookingRepository.save(booking);
        return toResponseDto(saved);
    }

    public List<BookingResponseDto> getBookingsByDate(LocalDate travelDate) {
        return bookingRepository.findByTravelDate(travelDate)
                .stream()
                .map(this::toResponseDto)
                .toList();
    }

    public List<String> getBookedSeatsByDate(LocalDate travelDate) {
        return bookingRepository.findBookedSeatsByTravelDate(travelDate);
    }

    private void validateSeatsExist(List<String> seatNumbers) {
        for (String seatNumber : seatNumbers) {
            seatRepository.findBySeatNumber(seatNumber)
                    .orElseThrow(() -> new InvalidSeatException("Seat " + seatNumber + " does not exist"));
        }
    }

    private void validateSeatsNotAlreadyBooked(List<String> requestedSeats, LocalDate travelDate) {
        List<String> alreadyBooked = bookingRepository.findBookedSeatsByTravelDate(travelDate);
        for (String seat : requestedSeats) {
            if (alreadyBooked.contains(seat)) {
                throw new SeatAlreadyBookedException("Seat " + seat + " is already booked for " + travelDate);
            }
        }
    }

    private void validateMobileSeatLimit(String mobileNumber, LocalDate travelDate, int newSeatCount) {
        List<Booking> existingBookings = bookingRepository.findByMobileNumberAndTravelDate(mobileNumber, travelDate);
        int alreadyBookedCount = existingBookings.stream()
                .mapToInt(b -> b.getSeatNumbers().size())
                .sum();

        if (alreadyBookedCount + newSeatCount > MAX_SEATS_PER_MOBILE_PER_DAY) {
            throw new SeatLimitExceededException(
                    "Mobile number " + mobileNumber + " has already booked " + alreadyBookedCount +
                            " seat(s). Cannot book " + newSeatCount + " more. Max allowed is " + MAX_SEATS_PER_MOBILE_PER_DAY + " per day."
            );
        }
    }

    private BookingResponseDto toResponseDto(Booking booking) {
        return new BookingResponseDto(
                booking.getBookingId(),
                booking.getTravelDate(),
                booking.getMobileNumber(),
                booking.getSeatNumbers()
        );
    }
}