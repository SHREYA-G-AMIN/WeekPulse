import { Link, useLocation, useNavigate } from "react-router-dom";
import { logoutUser } from "../api/api";

export default function Navbar() {
  const navigate = useNavigate();
  const location = useLocation();
  const user = JSON.parse(localStorage.getItem("user") || "null");
  const logout = async () => { try { await logoutUser(); } finally { localStorage.removeItem("user"); localStorage.removeItem("token"); navigate("/login"); } };
  return (
    <header className="topbar">
      <Link className="brand" to="/dashboard"><span className="brand-mark">W</span><span>WeekPulse</span></Link>
      <nav>
        <Link className={location.pathname === "/dashboard" ? "active" : ""} to="/dashboard">Overview</Link>
        <Link className={location.pathname === "/today" ? "active" : ""} to="/today">Today</Link>
        <Link className={location.pathname === "/create-plan" ? "active" : ""} to="/create-plan">New plan</Link>
      </nav>
      <div className="account"><span className="avatar">{user?.name?.[0]?.toUpperCase()}</span><span className="account-name">{user?.name}</span><button className="ghost small" onClick={logout}>Log out</button></div>
    </header>
  );
}
