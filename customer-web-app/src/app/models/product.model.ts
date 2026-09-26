export interface Product {
  id: number;
  name: string;
  price: number;
  quantity: number;
}

export interface ProductResponse {
  _embedded: {
    products: Product[];
  };
}
