export interface OrderItemRequest {
  productId: number;
  quantity: number;
}

export interface OrderItemResponse {
  id: number;
  productId: number;
  productName: string;
  quantity: number;
  price: number;
  subtotal: number;
}

export interface Order {
  id: number;
  customerName: string;
  status:
    | "PENDING"
    | "PAID"
    | "PROCESSING"
    | "SHIPPED"
    | "DELIVERED"
    | "CANCELLED"
    | "EXPIRED";
  total: number;
  createdAt: string;
  expiresAt: string;
  items: OrderItemResponse[];
}

export interface CreateOrderRequest {
  customerName: string;
  items: OrderItemRequest[];
}
