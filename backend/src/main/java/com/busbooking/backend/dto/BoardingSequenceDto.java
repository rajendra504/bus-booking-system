package com.busbooking.backend.dto;

import java.util.List;

public class BoardingSequenceDto {

    private int sequence;
    private String bookingId;
    private String mobileNumber;
    private List<String> seatNumbers;
    private int maxRowNumber;

    public BoardingSequenceDto() {}

    public BoardingSequenceDto(int sequence, String bookingId, String mobileNumber, List<String> seatNumbers, int maxRowNumber) {
        this.sequence = sequence;
        this.bookingId = bookingId;
        this.mobileNumber = mobileNumber;
        this.seatNumbers = seatNumbers;
        this.maxRowNumber = maxRowNumber;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public String getBookingId() {
        return bookingId;
    }

    public void setBookingId(String bookingId) {
        this.bookingId = bookingId;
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

    public int getMaxRowNumber() {
        return maxRowNumber;
    }

    public void setMaxRowNumber(int maxRowNumber) {
        this.maxRowNumber = maxRowNumber;
    }
}