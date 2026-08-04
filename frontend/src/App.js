import { BrowserRouter, Navigate, Route, Routes } from "react-router-dom";
import Navbar from "./components/Navbar";
import Login from "./pages/Login";
import Signup from "./pages/Signup";
import Dashboard from "./pages/Dashboard";
import CreateWeeklyPlan from "./pages/CreateWeeklyPlan";
import Subjects from "./pages/Subjects";
import Tasks from "./pages/Tasks";
import Today from "./pages/Today";
import WeeklyReview from "./pages/WeeklyReview";
import ForgotPassword from "./pages/ForgotPassword";
import ResetPassword from "./pages/ResetPassword";
import "./App.css";
import { AmbientGrid } from "./components/PulseGraphic";

const user = () => localStorage.getItem("token") ? JSON.parse(localStorage.getItem("user") || "null") : null;
const Protected = ({ children }) => user() ? children : <Navigate to="/login" replace />;
const Shell = ({ children }) => <Protected><AmbientGrid /><Navbar /><div className="route-reveal">{children}</div></Protected>;

export default function App() {
  return (
    <BrowserRouter>
      <Routes>
        <Route path="/" element={<Navigate to={user() ? "/dashboard" : "/login"} replace />} />
        <Route path="/login" element={<Login />} />
        <Route path="/signup" element={<Signup />} />
        <Route path="/forgot-password" element={<ForgotPassword />} />
        <Route path="/reset-password" element={<ResetPassword />} />
        <Route path="/dashboard" element={<Shell><Dashboard /></Shell>} />
        <Route path="/today" element={<Shell><Today /></Shell>} />
        <Route path="/review/:planId" element={<Shell><WeeklyReview /></Shell>} />
        <Route path="/create-plan" element={<Shell><CreateWeeklyPlan /></Shell>} />
        <Route path="/edit-plan/:planId" element={<Shell><CreateWeeklyPlan /></Shell>} />
        <Route path="/subjects/:planId" element={<Shell><Subjects /></Shell>} />
        <Route path="/tasks/:subjectId" element={<Shell><Tasks /></Shell>} />
        <Route path="*" element={<Navigate to="/" replace />} />
      </Routes>
    </BrowserRouter>
  );
}
