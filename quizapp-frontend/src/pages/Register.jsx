import { useState } from "react";
import api from "../api/axios";
import { Button } from "@/components/ui/button";
import { Input } from "@/components/ui/input";
import { Card } from "@/components/ui/card";

export default function Register() {
  const [username, setUsername] = useState("");
  const [password, setPassword] = useState("");
  const [role, setRole] = useState("STUDENT");

  async function handleRegister() {
    await api.post("/auth/register", {
      username,
      password,
      role,
    });

    alert("Registered ✅ Now Login");
  }

  return (
    <div className="flex justify-center items-center min-h-screen bg-gray-100">
      <Card className="p-8 w-[400px] space-y-4">
        <h2 className="text-xl font-bold">Register</h2>

        <Input placeholder="Username" onChange={(e) => setUsername(e.target.value)} />
        <Input placeholder="Password" type="password" onChange={(e) => setPassword(e.target.value)} />

        <select
          className="w-full border rounded p-2"
          value={role}
          onChange={(e) => setRole(e.target.value)}
        >
          <option value="TEACHER">Teacher</option>
          <option value="STUDENT">Student</option>
        </select>

        <Button className="w-full" onClick={handleRegister}>
          Register
        </Button>
      </Card>
    </div>
  );
}
