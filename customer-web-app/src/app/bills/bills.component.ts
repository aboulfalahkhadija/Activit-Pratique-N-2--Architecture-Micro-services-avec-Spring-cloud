import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { BillingService } from '../services/billing.service';
import { Bill } from '../models/bill.model';

@Component({
  selector: 'app-bills',
  templateUrl: './bills.component.html',
  styleUrls: ['./bills.component.css']
})
export class BillsComponent implements OnInit {
  bills: Bill[] = [];
  customerId!: number;
  errorMessage: string = '';
  loading: boolean = true;

  constructor(private billingService: BillingService,
              private route: ActivatedRoute,
              private router: Router) { }

  ngOnInit(): void {
    this.customerId = this.route.snapshot.params['customerId'];
    this.billingService.getBillsByCustomerId(this.customerId).subscribe({
      next: (data) => {
        this.bills = data;
        this.loading = false;
      },
      error: (err) => {
        this.errorMessage = 'Erreur lors du chargement des factures: ' + err.message;
        this.loading = false;
      }
    });
  }

  viewDetails(billId: number): void {
    this.router.navigateByUrl(`/bill-details/${billId}`);
  }
}
