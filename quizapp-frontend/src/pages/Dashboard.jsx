import { jwtDecode } from "jwt-decode";
import TeacherDashboard from "./TeacherDashboard";
import StudentDashboard from "./StudentDashboard";

export default function Dashboard() {
  const token = localStorage.getItem("token");
  const decoded = jwtDecode(token);

  const role = decoded.role;

  return role === "TEACHER" ? <TeacherDashboard /> : <StudentDashboard />;
}
