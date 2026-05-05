package com.busbooking.backend.dto;

import java.time.LocalDate;
import java.util.List;

public class BookingResponseDto {

    private String bookingId;
    private LocalDate travelDate;
    private String mobileNumber;
    private List<String> seatNumbers;

    public BookingResponseDto() {}

    public BookingResponseDto(String bookingId, LocalDate travelDate, String mobileNumber, List<String> seatNumbers) {
        this.bookingId = bookingId;
        this.travelDate = travelDate;
        this.mobileNumber = mobileNumber;
        this.seatNumbers = seatNumbers;
    }

    public String getBookingId() {
        return bookingId;
    }

    public void setBookingId(String bookingId) {
        this.bookingId = bookingId;
    }

    public LocalDate getTravelDate() {
        return travelDate;
    }

    public void setTravelDate(LocalDate travelDate) {
        this.travelDate = travelDate;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public List<String> getSeatNumbers() {
        return seatNumbers;
    }

    public void setSeatNumbers(List<String> seatNumbers) {
        this.seatNumbers = seatNumbers;
    }
}