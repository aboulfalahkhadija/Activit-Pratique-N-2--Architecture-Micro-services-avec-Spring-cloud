import { Component, OnInit } from '@angular/core';
import { CustomerService } from '../services/customer.service';
import { Customer } from '../models/customer.model';
import { Router } from '@angular/router';

@Component({
  selector: 'app-customers',
  templateUrl: './customers.component.html',
  styleUrls: ['./customers.component.css']
})
export class CustomersComponent implements OnInit {
  customers: Customer[] = [];
  errorMessage: string = '';
  loading: boolean = true;

  constructor(private customerService: CustomerService, private router: Router) { }

  ngOnInit(): void {
    this.customerService.getCustomers().subscribe({
      next: (data) => {
        this.customers = data._embedded ? data._embedded.customers : [];
        this.loading = false;
      },
      error: (err) => {
        this.errorMessage = 'Erreur lors du chargement des clients: ' + err.message;
        this.loading = false;
      }
    });
  }

  getBills(customer: Customer): void {
    this.router.navigateByUrl(`/bills/${customer.id}`);
  }
}
