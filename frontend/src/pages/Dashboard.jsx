/* eslint-disable react-hooks/exhaustive-deps */
import { useEffect, useMemo, useState } from "react";
import { useNavigate } from "react-router-dom";
import { deleteWeeklyPlan, getStreak, getWeeklyPlans } from "../api/api";
import { PulseGraphic } from "../components/PulseGraphic";

export default function Dashboard() {
  const navigate = useNavigate(); const user = JSON.parse(localStorage.getItem("user"));
  const [plans, setPlans] = useState([]); const [streak, setStreak] = useState({currentStreak:0,longestStreak:0}); const [loading,setLoading]=useState(true);
  const load = async () => { try { const [p,s] = await Promise.all([getWeeklyPlans(user.userId),getStreak(user.userId)]); setPlans(p.data); setStreak(s.data || {}); } finally { setLoading(false); } };
  useEffect(() => { load(); }, []);
  const active = useMemo(() => plans.find(p => { const now = new Date().toISOString().slice(0,10); return p.weekStart <= now && p.weekEnd >= now; }) || plans[0], [plans]);
  const remove = async (event, id) => { event.stopPropagation(); if (!window.confirm("Delete this weekly plan and all of its tasks?")) return; await deleteWeeklyPlan(id,user.userId); setPlans(items=>items.filter(p=>p.planId!==id)); };
  const edit = (event, plan) => { event.stopPropagation(); navigate(`/edit-plan/${plan.planId}`,{state:{plan}}); };
  const date = value => new Date(`${value}T00:00:00`).toLocaleDateString("en-IN",{day:"numeric",month:"short"});
  return <main className="page"><section className="dashboard-hero"><div className="hero-copy"><p className="eyebrow">Your study command centre</p><h1>Good {new Date().getHours()<12?"morning":new Date().getHours()<18?"afternoon":"evening"}, <em>{user.name.split(" ")[0]}.</em></h1><p className="muted">Keep the plan realistic, then keep showing up.</p><button className="primary arrow-button" onClick={()=>navigate("/create-plan")}><span>Create weekly plan</span><b>↗</b></button></div><div className="hero-visual"><div className="visual-label"><span>LIVE RHYTHM</span><i/> <strong>{streak.currentStreak || 0} day streak</strong></div><PulseGraphic compact /></div></section>
    <section className="stats-grid"><article className="stat"><span>Active goal</span><strong>{active ? `${active.totalHours}h` : "—"}</strong><small>{active ? `${date(active.weekStart)} – ${date(active.weekEnd)}` : "Create your first plan"}</small></article><article className="stat accent"><span>Current streak</span><strong>{streak.currentStreak || 0} <i>days</i></strong><small>Longest: {streak.longestStreak || 0} days</small></article><article className="stat"><span>Weeks planned</span><strong>{plans.length}</strong><small>One thoughtful week at a time</small></article></section>
    <section className="section-head"><div><p className="eyebrow">Planning history</p><h2>Your weekly plans</h2></div></section>
    {loading ? <div className="skeleton-card"/> : plans.length===0 ? <section className="empty"><div className="empty-icon">↗</div><h2>Plan your first focused week</h2><p>Choose your dates and available hours. You can organise subjects and tasks next.</p><button className="primary" onClick={()=>navigate("/create-plan")}>Create my first plan</button></section> : <section className="plan-grid">{plans.map((plan,index)=><article className="plan-card" key={plan.planId} onClick={()=>navigate(`/subjects/${plan.planId}`,{state:{plan}})}><div className="plan-top"><span className={`badge ${index===0?"current":""}`}>{index===0?"Latest plan":"Past plan"}</span><div className="plan-actions"><button className="text-button" title="Edit plan" onClick={e=>edit(e,plan)}>Edit</button><button className="icon-button danger-text" title="Delete plan" onClick={e=>remove(e,plan.planId)}>×</button></div></div><h3>{date(plan.weekStart)} — {date(plan.weekEnd)}</h3><div className="hours"><strong>{plan.totalHours}</strong><span>hours<br/>planned</span></div><div className="card-link">Open plan <span>→</span></div></article>)}</section>}
  </main>;
}
