import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { BillingService } from '../services/billing.service';
import { Bill } from '../models/bill.model';

@Component({
  selector: 'app-bill-details',
  templateUrl: './bill-details.component.html',
  styleUrls: ['./bill-details.component.css']
})
export class BillDetailsComponent implements OnInit {
  billId!: number;
  bill!: Bill;
  errorMessage: string = '';
  loading: boolean = true;

  constructor(private billingService: BillingService, private route: ActivatedRoute) { }

  ngOnInit(): void {
    this.billId = this.route.snapshot.params['billId'];
    this.billingService.getFullBill(this.billId).subscribe({
      next: (data) => {
        this.bill = data;
        this.loading = false;
      },
      error: (err) => {
        this.errorMessage = 'Erreur lors du chargement de la facture: ' + err.message;
        this.loading = false;
      }
    });
  }

  calculateTotal(): number {
    if (!this.bill || !this.bill.productItems) return 0;
    return this.bill.productItems.reduce((acc, item) => acc + (item.price * item.quantity), 0);
  }
}
