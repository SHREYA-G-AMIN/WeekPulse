import { useState } from "react";
import { Link } from "react-router-dom";
import { forgotPassword, getErrorMessage } from "../api/api";
import { PulseGraphic } from "../components/PulseGraphic";

export default function ForgotPassword(){
  const[email,setEmail]=useState("");const[message,setMessage]=useState("");const[error,setError]=useState("");const[loading,setLoading]=useState(false);
  const submit=async e=>{e.preventDefault();setLoading(true);setError("");try{const{data}=await forgotPassword(email);setMessage(data.message);}catch(err){setError(getErrorMessage(err));}finally{setLoading(false);}};
  return <main className="auth-page"><section className="auth-intro"><div className="brand light"><span className="brand-mark">W</span>WeekPulse</div><div className="auth-message"><p className="eyebrow">Find your way back</p><h1>A small reset. Your <em>momentum</em> stays.</h1><p>We will send a secure, single-use link that expires in 30 minutes.</p></div><PulseGraphic/><div className="quote">Your plans will be waiting.</div></section><section className="auth-panel"><form className="auth-card" onSubmit={submit}><p className="eyebrow">Password reset</p><h2>Check your inbox</h2><p className="muted">Enter the email connected to your account.</p>{error&&<div className="alert">{error}</div>}{message&&<div className="success-message">{message}</div>}<label>Email address<input required type="email" autoComplete="email" value={email} onChange={e=>setEmail(e.target.value)} placeholder="you@example.com"/></label><button className="primary full" disabled={loading}>{loading?"Sending…":"Send reset link"}</button><p className="auth-switch"><Link to="/login">← Back to sign in</Link></p></form></section></main>;
}
