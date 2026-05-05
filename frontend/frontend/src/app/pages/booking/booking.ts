import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ReactiveFormsModule, FormBuilder, FormGroup, Validators } from '@angular/forms';
import { BookingService } from '../../services/booking.service';
import { BookingResponse } from '../../models/booking';
import { SeatLayoutComponent } from "../../components/seat-layout/seat-layout";
import { BookingConfirmationModalComponent } from "../../components/booking-confirmation-modal/booking-confirmation-modal";

@Component({
  selector: 'app-booking',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule, SeatLayoutComponent, BookingConfirmationModalComponent],
  templateUrl: './booking.html',
  styleUrl: './booking.scss'
})
export class BookingComponent implements OnInit {

  bookingForm: FormGroup;
  bookedSeats: string[] = [];
  selectedSeats: string[] = [];
  confirmedBooking: BookingResponse | null = null;
  errorMessage: string = '';
  loading: boolean = false;

  constructor(private fb: FormBuilder, private bookingService: BookingService) {
    this.bookingForm = this.fb.group({
      travelDate: ['', Validators.required],
      mobileNumber: ['', [Validators.required, Validators.pattern('^[6-9]\\d{9}$')]]
    });
  }

  ngOnInit(): void { }

  onDateChange(): void {
    const date = this.bookingForm.get('travelDate')?.value;
    if (date) {
      this.selectedSeats = [];
      this.bookedSeats = [];
      this.errorMessage = '';
      this.bookingService.getBookedSeats(date).subscribe({
        next: (seats) => this.bookedSeats = seats,
        error: () => this.bookedSeats = []
      });
    }
  }

  onSeatToggled(seatId: string): void {
    const index = this.selectedSeats.indexOf(seatId);
    if (index > -1) {
      this.selectedSeats = this.selectedSeats.filter(s => s !== seatId);
    } else {
      if (this.selectedSeats.length >= 6) {
        this.errorMessage = 'You can select a maximum of 6 seats.';
        return;
      }
      this.selectedSeats = [...this.selectedSeats, seatId];
      this.errorMessage = '';
    }
  }

  onSubmit(): void {
    if (this.bookingForm.invalid) {
      this.bookingForm.markAllAsTouched();
      return;
    }
    if (this.selectedSeats.length === 0) {
      this.errorMessage = 'Please select at least one seat.';
      return;
    }

    this.loading = true;
    this.errorMessage = '';

    const payload = {
      travelDate: this.bookingForm.get('travelDate')?.value,
      mobileNumber: this.bookingForm.get('mobileNumber')?.value,
      seatNumbers: this.selectedSeats
    };

    this.bookingService.createBooking(payload).subscribe({
      next: (response) => {
        this.confirmedBooking = response;
        this.loading = false;
      },
      error: (err) => {
        this.errorMessage = err.error?.message || 'Booking failed. Please try again.';
        this.loading = false;
      }
    });
  }
  get today(): string {
    return new Date().toISOString().split('T')[0];
  }
  onModalClosed(): void {
    this.confirmedBooking = null;
    this.selectedSeats = [];
    const date = this.bookingForm.get('travelDate')?.value;
    if (date) {
      this.bookingService.getBookedSeats(date).subscribe({
        next: (seats) => this.bookedSeats = seats
      });
    }
  }
}
