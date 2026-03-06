import { useState } from "react";
import api from "../api/axios";
import { Button } from "@/components/ui/button";
import { Input } from "@/components/ui/input";

export default function TeacherDashboard() {
  const [category, setCategory] = useState("");
  const [numQ, setNumQ] = useState(5);
  const [title, setTitle] = useState("");

  async function createQuiz() {
    await api.post("/quiz/create", {
      categoryName: category,
      numQuestions: numQ,
      title,
    });

    alert("Quiz Created ✅");
  }

  return (
    <div className="p-10 space-y-4">
      <h1 className="text-2xl font-bold">Teacher Dashboard</h1>

      <Input placeholder="Quiz Title" onChange={(e) => setTitle(e.target.value)} />
      <Input placeholder="Category" onChange={(e) => setCategory(e.target.value)} />
      <Input
        placeholder="Number of Questions"
        type="number"
        onChange={(e) => setNumQ(e.target.value)}
      />

      <Button onClick={createQuiz}>Create Quiz</Button>
    </div>
  );
}
