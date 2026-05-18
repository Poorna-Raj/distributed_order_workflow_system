export interface Product {
  id: number;
  name: string;
  stock: number;
  price: number;
}

export interface CreateProductRequest {
  name: string;
  stock: number;
  price: number;
}
