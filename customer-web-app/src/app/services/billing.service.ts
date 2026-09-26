import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Bill } from '../models/bill.model';

@Injectable({
  providedIn: 'root'
})
export class BillingService {
  private gatewayUrl = 'http://localhost:8888';

  constructor(private http: HttpClient) { }

  getBillsByCustomerId(customerId: number): Observable<Bill[]> {
    return this.http.get<Bill[]>(`${this.gatewayUrl}/BILLING-SERVICE/bills/byCustomerId/${customerId}`);
  }

  getFullBill(billId: number): Observable<Bill> {
    return this.http.get<Bill>(`${this.gatewayUrl}/BILLING-SERVICE/fullBill/${billId}`);
  }
}
