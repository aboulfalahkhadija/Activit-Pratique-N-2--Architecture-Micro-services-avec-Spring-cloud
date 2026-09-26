import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { CustomerResponse } from '../models/customer.model';

@Injectable({
  providedIn: 'root'
})
export class CustomerService {
  private gatewayUrl = 'http://localhost:8888';

  constructor(private http: HttpClient) { }

  getCustomers(): Observable<CustomerResponse> {
    return this.http.get<CustomerResponse>(`${this.gatewayUrl}/CUSTOMER-SERVICE/customers`);
  }
}
