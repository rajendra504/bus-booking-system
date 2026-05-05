import { Component, Input, Output, EventEmitter } from '@angular/core';
import { CommonModule } from '@angular/common';
import { BookingResponse } from '../../models/booking';

@Component({
  selector: 'app-booking-confirmation-modal',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './booking-confirmation-modal.html',
  styleUrl: './booking-confirmation-modal.scss'
})
export class BookingConfirmationModalComponent {

  @Input() booking: BookingResponse | null = null;
  @Output() closed = new EventEmitter<void>();

  onClose(): void {
    this.closed.emit();
  }
}
