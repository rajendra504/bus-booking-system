package com.busbooking.backend.exception;

public class SeatLimitExceededException extends RuntimeException {

    public SeatLimitExceededException(String message) {
        super(message);
    }
}