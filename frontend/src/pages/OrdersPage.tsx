import { useEffect, useState } from "react";
import api from "../api/axios";
import OrderCard from "../components/OrderCard";
import PageWrapper from "../components/PageWrapper";
import type { Order } from "../types/Order";

function OrdersPage() {
  const [orders, setOrders] = useState<Order[]>([]);

  const fetchOrders = async () => {
    const res = await api.get("/orders");
    setOrders(res.data);
  };

  useEffect(() => {
    fetchOrders();
  }, []);

  return (
    <PageWrapper>
      <div className="mb-8">
        <h1 className="text-3xl font-bold">Orders</h1>

        <p className="mt-1 text-gray-500">Customer order management</p>
      </div>

      <div className="space-y-6">
        {orders.map((order) => (
          <OrderCard key={order.id} order={order} />
        ))}
      </div>
    </PageWrapper>
  );
}

export default OrdersPage;
