import { Component, Input, Output, EventEmitter, OnChanges } from '@angular/core';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-seat-layout',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './seat-layout.html',
  styleUrl: './seat-layout.scss'
})
export class SeatLayoutComponent implements OnChanges {

  @Input() bookedSeats: string[] = [];
  @Input() selectedSeats: string[] = [];
  @Output() seatToggled = new EventEmitter<string>();

  rows: { row: number; seats: { id: string; column: string }[] }[] = [];

  ngOnChanges(): void {
    this.buildLayout();
  }

  buildLayout(): void {
    this.rows = [];
    for (let row = 1; row <= 15; row++) {
      this.rows.push({
        row,
        seats: [
          { id: `A${row}`, column: 'A' },
          { id: `B${row}`, column: 'B' },
          { id: `C${row}`, column: 'C' },
          { id: `D${row}`, column: 'D' }
        ]
      });
    }
  }

  getSeatStatus(seatId: string): string {
    if (this.bookedSeats.includes(seatId)) return 'booked';
    if (this.selectedSeats.includes(seatId)) return 'selected';
    return 'available';
  }

  onSeatClick(seatId: string): void {
    if (this.bookedSeats.includes(seatId)) return;
    this.seatToggled.emit(seatId);
  }
}
