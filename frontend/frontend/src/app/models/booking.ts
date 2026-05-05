export interface BookingRequest {
  travelDate: string;
  mobileNumber: string;
  seatNumbers: string[];
}

export interface BookingResponse {
  bookingId: string;
  travelDate: string;
  mobileNumber: string;
  seatNumbers: string[];
}