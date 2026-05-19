import type { Product } from "../types/Product";

interface Props {
  product: Product;
}

function ProductCard({ product }: Props) {
  return (
    <div className="rounded-2xl border bg-white p-5 shadow-sm transition hover:shadow-md">
      <div className="mb-4 flex items-start justify-between">
        <div>
          <h2 className="text-lg font-semibold">{product.name}</h2>

          <p className="mt-1 text-sm text-gray-500">Product ID: {product.id}</p>
        </div>

        <span className="rounded-full bg-gray-100 px-3 py-1 text-xs font-medium">
          Stock: {product.stock}
        </span>
      </div>

      <div className="mt-6 flex items-center justify-between">
        <p className="text-2xl font-bold">Rs. {product.price}</p>

        <button className="rounded-lg bg-black px-4 py-2 text-sm text-white">
          Add
        </button>
      </div>
    </div>
  );
}

export default ProductCard;
