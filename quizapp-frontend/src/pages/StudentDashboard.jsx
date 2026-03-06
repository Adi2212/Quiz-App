import { Button } from "@/components/ui/button";
import { useNavigate } from "react-router-dom";

export default function StudentDashboard() {
  const navigate = useNavigate();

  return (
    <div className="p-10">
      <h1 className="text-2xl font-bold">Student Dashboard</h1>

      <Button className="mt-4" onClick={() => navigate("/attempt/1")}>
        Attempt Quiz #1
      </Button>
    </div>
  );
}
