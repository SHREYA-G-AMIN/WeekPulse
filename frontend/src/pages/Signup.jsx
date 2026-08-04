import { useState } from "react";
import { Link, useNavigate } from "react-router-dom";
import { getErrorMessage, signupUser } from "../api/api";
import { PulseGraphic } from "../components/PulseGraphic";

export default function Signup() {
  const navigate = useNavigate();
  const [form, setForm] = useState({ name:"", email:"", password:"" });
  const [error, setError] = useState(""); const [loading, setLoading] = useState(false);
  const submit = async (event) => { event.preventDefault(); setLoading(true); setError(""); try { await signupUser(form); navigate("/login", { replace:true }); } catch(err) { setError(getErrorMessage(err)); } finally { setLoading(false); } };
  return <main className="auth-page"><section className="auth-intro"><div className="brand light"><span className="brand-mark">W</span>WeekPulse</div><div className="auth-message"><p className="eyebrow">A calmer way to study</p><h1>Give your goals a place to become <em>real.</em></h1><p>Plan your capacity, organise subjects, and finish the tasks that matter most.</p></div><PulseGraphic /><div className="quote">Your week. Your rhythm. Your progress.</div></section><section className="auth-panel"><form className="auth-card" onSubmit={submit}><p className="eyebrow">Get started</p><h2>Create your account</h2><p className="muted">Your first focused week starts here.</p>{error && <div className="alert">{error}</div>}<label>Name<input required minLength="2" value={form.name} onChange={e=>setForm({...form,name:e.target.value})} placeholder="Your name" /></label><label>Email address<input required type="email" value={form.email} onChange={e=>setForm({...form,email:e.target.value})} placeholder="you@example.com" /></label><label>Password<input required type="password" minLength="8" value={form.password} onChange={e=>setForm({...form,password:e.target.value})} placeholder="At least 8 characters" /></label><button className="primary full" disabled={loading}>{loading ? "Creating account…" : "Create account"}</button><p className="auth-switch">Already have an account? <Link to="/login">Sign in</Link></p></form></section></main>;
}
