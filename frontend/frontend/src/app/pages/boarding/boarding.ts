import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ReactiveFormsModule, FormBuilder, FormGroup, Validators } from '@angular/forms';
import { BoardingService } from '../../services/boarding.service';
import { BoardingSequence } from '../../models/boarding';

@Component({
  selector: 'app-boarding',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './boarding.html',
  styleUrl: './boarding.scss'
})
export class BoardingComponent {

  filterForm: FormGroup;
  boardingList: BoardingSequence[] = [];
  loading: boolean = false;
  errorMessage: string = '';
  searched: boolean = false;

  constructor(private fb: FormBuilder, private boardingService: BoardingService) {
    this.filterForm = this.fb.group({
      travelDate: ['', Validators.required]
    });
  }

  onSearch(): void {
    if (this.filterForm.invalid) {
      this.filterForm.markAllAsTouched();
      return;
    }

    this.loading = true;
    this.errorMessage = '';
    this.searched = true;

    const date = this.filterForm.get('travelDate')?.value;

    this.boardingService.getBoardingSequence(date).subscribe({
      next: (data) => {
        this.boardingList = data;
        this.loading = false;
      },
      error: (err) => {
        this.errorMessage = err.error?.message || 'Failed to fetch boarding sequence.';
        this.loading = false;
      }
    });
  }

  callPassenger(mobile: string): void {
    window.open(`tel:${mobile}`);
  }
}
