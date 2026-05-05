import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { BoardingSequence } from '../models/boarding';

@Injectable({
  providedIn: 'root'
})
export class BoardingService {

  private baseUrl = 'http://localhost:8080/api/boarding';

  constructor(private http: HttpClient) { }

  getBoardingSequence(travelDate: string): Observable<BoardingSequence[]> {
    const params = new HttpParams().set('travelDate', travelDate);
    return this.http.get<BoardingSequence[]>(`${this.baseUrl}/sequence`, { params });
  }
}
