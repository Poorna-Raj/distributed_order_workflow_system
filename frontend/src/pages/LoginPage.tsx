import { useState } from "react";
import api from "../api/axios";
import { Link, useNavigate } from "react-router-dom";

function LoginPage() {
  const navigate = useNavigate();

  const [form, setForm] = useState({
    email: "",
    password: "",
  });

  const login = async (e: React.FormEvent) => {
    e.preventDefault();

    try {
      const res = await api.post("/auth/login", form);

      localStorage.setItem("accessToken", res.data.accessToken);

      localStorage.setItem("refreshToken", res.data.refreshToken);

      navigate("/products");
    } catch (err: any) {
      alert(err.response?.data?.message || "Login failed");
    }
  };

  return (
    <div className="flex min-h-screen items-center justify-center bg-gray-100 p-6">
      <form
        onSubmit={login}
        className="w-full max-w-md rounded-3xl bg-white p-8 shadow-lg"
      >
        <h1 className="mb-2 text-3xl font-bold">Welcome Back</h1>

        <p className="mb-8 text-gray-500">Login to continue</p>

        <div className="space-y-4">
          <input
            type="email"
            placeholder="Email"
            className="w-full rounded-xl border p-3 outline-none focus:border-black"
            onChange={(e) =>
              setForm({
                ...form,
                email: e.target.value,
              })
            }
          />

          <input
            type="password"
            placeholder="Password"
            className="w-full rounded-xl border p-3 outline-none focus:border-black"
            onChange={(e) =>
              setForm({
                ...form,
                password: e.target.value,
              })
            }
          />
        </div>

        <button className="mt-6 w-full rounded-xl bg-black py-3 font-medium text-white">
          Login
        </button>

        <p className="mt-6 text-center text-sm text-gray-500">
          No account?{" "}
          <Link to="/register" className="font-medium text-black">
            Register
          </Link>
        </p>
      </form>
    </div>
  );
}

export default LoginPage;
