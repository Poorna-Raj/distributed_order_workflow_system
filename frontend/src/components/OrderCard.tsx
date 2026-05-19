import type { Order } from "../types/Order";

interface Props {
  order: Order;
}

function OrderCard({ order }: Props) {
  return (
    <div className="rounded-2xl border bg-white p-6 shadow-sm">
      <div className="mb-5 flex items-center justify-between">
        <div>
          <h2 className="text-lg font-semibold">{order.customerName}</h2>

          <p className="text-sm text-gray-500">Order #{order.id}</p>
        </div>

        <span className="rounded-full bg-black px-3 py-1 text-xs text-white">
          {order.status}
        </span>
      </div>

      <div className="space-y-3">
        {order.items.map((item) => (
          <div
            key={item.id}
            className="flex items-center justify-between rounded-lg bg-gray-50 p-3"
          >
            <div>
              <p className="font-medium">{item.productName}</p>

              <p className="text-sm text-gray-500">Qty: {item.quantity}</p>
            </div>

            <p className="font-semibold">Rs. {item.subtotal}</p>
          </div>
        ))}
      </div>

      <div className="mt-5 border-t pt-4 text-right">
        <p className="text-lg font-bold">Total: Rs. {order.total}</p>
      </div>
    </div>
  );
}

export default OrderCard;
