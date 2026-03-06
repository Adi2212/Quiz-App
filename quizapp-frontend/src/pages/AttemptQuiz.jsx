import { useEffect, useState } from "react";
import api from "../api/axios";
import { Button } from "@/components/ui/button";
import { useParams } from "react-router-dom";

export default function AttemptQuiz() {
  const { id } = useParams();
  const [questions, setQuestions] = useState([]);
  const [responses, setResponses] = useState([]);

  useEffect(() => {
    async function fetchQuiz() {
      const res = await api.get(`/quiz/get/${id}`);
      setQuestions(res.data);
    }
    fetchQuiz();
  }, []);

  function selectAnswer(qid, ans) {
    setResponses((prev) => [...prev, { id: qid, response: ans }]);
  }

  async function submitQuiz() {
    const res = await api.post(`/quiz/submit/${id}`, responses);
    alert("Score: " + res.data);
  }

  return (
    <div className="p-10 space-y-6">
      <h1 className="text-xl font-bold">Attempt Quiz</h1>

      {questions.map((q) => (
        <div key={q.id} className="border p-4 rounded">
          <p className="font-semibold">{q.questionTitle}</p>

          {[q.option1, q.option2, q.option3, q.option4].map((opt) => (
            <Button
              key={opt}
              className="m-2"
              variant="outline"
              onClick={() => selectAnswer(q.id, opt)}
            >
              {opt}
            </Button>
          ))}
        </div>
      ))}

      <Button onClick={submitQuiz}>Submit Quiz</Button>
    </div>
  );
}
