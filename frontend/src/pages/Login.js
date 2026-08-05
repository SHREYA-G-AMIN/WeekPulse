import { useState } from "react";
import { Link, Navigate, useNavigate } from "react-router-dom";
import { getErrorMessage, loginUser } from "../api/api";
import { PulseGraphic } from "../components/PulseGraphic";

export default function Login() {
  const navigate = useNavigate();
  const [form, setForm] = useState({ email: "", password: "" });
  const [error, setError] = useState("");
  const [loading, setLoading] = useState(false);
  if (localStorage.getItem("user")) return <Navigate to="/dashboard" replace />;
  const submit = async (event) => {
    event.preventDefault(); setError(""); setLoading(true);
    try { const { data } = await loginUser(form.email, form.password); localStorage.setItem("user", JSON.stringify(data.user)); localStorage.setItem("token", data.token); navigate("/dashboard"); }
    catch (err) { setError(getErrorMessage(err)); }
    finally { setLoading(false); }
  };
  return <main className="auth-page">
    <section className="auth-intro"><div className="brand light"><span className="brand-mark">W</span>WeekPulse</div><div className="auth-message"><p className="eyebrow">Plan with intention</p><h1>Turn every week into <em>visible</em> progress.</h1><p>Build focused study plans, break goals into manageable tasks, and keep your momentum alive.</p></div><PulseGraphic /><div className="quote">Small, focused actions. Every day.</div></section>
    <section className="auth-panel"><form className="auth-card" onSubmit={submit}><p className="eyebrow">Welcome back</p><h2>Continue your momentum</h2><p className="muted">Sign in to see this week's progress.</p>{error && <div className="alert">{error}</div>}<label>Email address<input type="email" required autoComplete="email" value={form.email} onChange={e => setForm({...form, email:e.target.value})} placeholder="you@example.com" /></label><label>Password<input type="password" required autoComplete="current-password" value={form.password} onChange={e => setForm({...form, password:e.target.value})} placeholder="Your password" /></label><div className="forgot-row"><Link to="/forgot-password">Forgot password?</Link></div><button className="primary full" disabled={loading}>{loading ? "Signing in…" : "Sign in"}</button><p className="auth-switch">New to WeekPulse? <Link to="/signup">Create an account</Link></p></form></section>
  </main>;
}
