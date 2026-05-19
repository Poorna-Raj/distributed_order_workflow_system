import { Link, useNavigate } from "react-router-dom";

function Navbar() {
  const navigate = useNavigate();

  const logout = () => {
    localStorage.clear();
    navigate("/");
  };

  return (
    <nav className="border-b bg-white">
      <div className="mx-auto flex max-w-7xl items-center justify-between px-6 py-4">
        <div className="flex items-center gap-6">
          <h1 className="text-xl font-bold">OWS</h1>

          <Link
            to="/products"
            className="text-sm text-gray-700 hover:text-black"
          >
            Products
          </Link>

          <Link to="/orders" className="text-sm text-gray-700 hover:text-black">
            Orders
          </Link>
        </div>

        <button
          onClick={logout}
          className="rounded-lg bg-black px-4 py-2 text-sm text-white"
        >
          Logout
        </button>
      </div>
    </nav>
  );
}

export default Navbar;
