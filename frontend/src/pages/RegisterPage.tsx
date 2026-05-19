import { useState } from "react";
import api from "../api/axios";
import { useNavigate } from "react-router-dom";

function RegisterPage() {
  const navigate = useNavigate();

  const [form, setForm] = useState({
    name: "",
    email: "",
    password: "",
    role: "ROLE_STAFF",
  });

  const register = async (e: React.FormEvent) => {
    e.preventDefault();

    try {
      await api.post("/auth/register", form);

      alert("Registered successfully");
      navigate("/");
    } catch (err: any) {
      alert(err.response?.data?.message || "Register failed");
    }
  };

  return (
    <div className="flex min-h-screen items-center justify-center bg-gray-100 p-6">
      <form
        onSubmit={register}
        className="w-full max-w-md rounded-3xl bg-white p-8 shadow-lg"
      >
        <h1 className="mb-6 text-3xl font-bold">Create Account</h1>

        <div className="space-y-4">
          <input
            placeholder="Name"
            className="w-full rounded-xl border p-3 outline-none focus:border-black"
            onChange={(e) =>
              setForm({
                ...form,
                name: e.target.value,
              })
            }
          />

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

          <select
            className="w-full rounded-xl border p-3 outline-none"
            onChange={(e) =>
              setForm({
                ...form,
                role: e.target.value,
              })
            }
          >
            <option value="ROLE_STAFF">STAFF</option>
            <option value="ROLE_ADMIN">ADMIN</option>
          </select>
        </div>

        <button className="mt-6 w-full rounded-xl bg-black py-3 text-white">
          Register
        </button>
      </form>
    </div>
  );
}

export default RegisterPage;
