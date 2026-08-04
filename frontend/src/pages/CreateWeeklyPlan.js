import { useMemo, useState } from "react";
import { useNavigate } from "react-router-dom";
import { createWeeklyPlan, getErrorMessage } from "../api/api";

const iso = d => d.toISOString().slice(0,10);
export default function CreateWeeklyPlan() {
  const navigate=useNavigate(); const user=JSON.parse(localStorage.getItem("user"));
  const monday=useMemo(()=>{const d=new Date(); const day=d.getDay()||7; d.setDate(d.getDate()-day+1); return iso(d);},[]);
  const endOfWeek=start=>{if(!start)return "";const d=new Date(`${start}T00:00:00`);d.setDate(d.getDate()+6);return iso(d);};
  const [form,setForm]=useState({weekStart:monday,weekEnd:endOfWeek(monday),totalHours:15}); const [error,setError]=useState(""); const [loading,setLoading]=useState(false);
  const submit=async e=>{e.preventDefault();setLoading(true);setError("");try{await createWeeklyPlan({...form,userId:user.userId,totalHours:Number(form.totalHours)});navigate("/dashboard");}catch(err){setError(getErrorMessage(err));}finally{setLoading(false);}};
  return <main className="page narrow"><button className="back-link" onClick={()=>navigate(-1)}>← Back to overview</button><section className="form-heading"><p className="eyebrow">Create a plan</p><h1>Design a week you can actually finish.</h1><p className="muted">Start with your real availability. You can divide these hours across subjects next.</p></section><form className="form-card" onSubmit={submit}>{error&&<div className="alert">{error}</div>}<div className="field-grid"><label>Week starts<input type="date" required value={form.weekStart} onChange={e=>setForm({...form,weekStart:e.target.value,weekEnd:endOfWeek(e.target.value)})}/></label><label>Week ends<input type="date" required min={form.weekStart} value={form.weekEnd} onChange={e=>setForm({...form,weekEnd:e.target.value})}/></label></div><label>Study-hour goal<div className="hour-input"><input type="number" min="1" max="100" required value={form.totalHours} onChange={e=>setForm({...form,totalHours:e.target.value})}/><span>hours this week</span></div></label><div className="capacity"><span>At this pace</span><strong>≈ {(Number(form.totalHours||0)/7).toFixed(1)} hours per day</strong></div><div className="form-actions"><button type="button" className="ghost" onClick={()=>navigate(-1)}>Cancel</button><button className="primary" disabled={loading}>{loading?"Creating…":"Create plan →"}</button></div></form></main>;
}
