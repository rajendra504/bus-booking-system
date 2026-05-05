import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { BookingRequest, BookingResponse } from '../models/booking';

@Injectable({
  providedIn: 'root'
})
export class BookingService {

  private baseUrl = 'http://localhost:8080/api/bookings';

  constructor(private http: HttpClient) { }

  createBooking(payload: BookingRequest): Observable<BookingResponse> {
    return this.http.post<BookingResponse>(this.baseUrl, payload);
  }

  getBookingsByDate(travelDate: string): Observable<BookingResponse[]> {
    const params = new HttpParams().set('travelDate', travelDate);
    return this.http.get<BookingResponse[]>(this.baseUrl, { params });
  }

  getBookedSeats(travelDate: string): Observable<string[]> {
    const params = new HttpParams().set('travelDate', travelDate);
    return this.http.get<string[]>(`${this.baseUrl}/seats/booked`, { params });
  }
}