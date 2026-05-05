import { BoardingComponent } from './pages/boarding/boarding';
import { BookingComponent } from './pages/booking/booking';
import { Routes } from '@angular/router';

export const routes: Routes = [
  { path: '', redirectTo: 'booking', pathMatch: 'full' },
  {
    path: 'booking',
    loadComponent: () => import('./pages/booking/booking').then(m => m.BookingComponent)
  },
  {
    path: 'boarding',
    loadComponent: () => import('./pages/boarding/boarding').then(m => m.BoardingComponent)
  }
];
