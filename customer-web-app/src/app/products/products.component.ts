import { Component, OnInit } from '@angular/core';
import { InventoryService } from '../services/inventory.service';
import { Product } from '../models/product.model';

@Component({
  selector: 'app-products',
  templateUrl: './products.component.html',
  styleUrls: ['./products.component.css']
})
export class ProductsComponent implements OnInit {
  products: Product[] = [];
  errorMessage: string = '';
  loading: boolean = true;

  constructor(private inventoryService: InventoryService) { }

  ngOnInit(): void {
    this.inventoryService.getProducts().subscribe({
      next: (data) => {
        this.products = data._embedded ? data._embedded.products : [];
        this.loading = false;
      },
      error: (err) => {
        this.errorMessage = 'Erreur lors du chargement des produits: ' + err.message;
        this.loading = false;
      }
    });
  }
}
