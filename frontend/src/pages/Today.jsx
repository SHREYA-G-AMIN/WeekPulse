/* eslint-disable react-hooks/exhaustive-deps */
import { useEffect, useMemo, useState } from "react";
import { getErrorMessage, getTodayTasks, updateSubtopic } from "../api/api";

const iso = date => date.toISOString().slice(0, 10);
export default function Today() {
  const user = JSON.parse(localStorage.getItem("user"));
  const [date, setDate] = useState(iso(new Date()));
  const [tasks, setTasks] = useState([]); const [loading, setLoading] = useState(true); const [error, setError] = useState("");
  const load = async () => { setLoading(true); try { setTasks((await getTodayTasks(date)).data); setError(""); } catch (e) { setError(getErrorMessage(e)); } finally { setLoading(false); } };
  useEffect(() => { load(); }, [date]);
  const toggle = async task => { const next=!task.completed; setTasks(list=>list.map(t=>t.subtopicId===task.subtopicId?{...t,completed:next}:t)); try { await updateSubtopic(task.subtopicId,next,user.userId); } catch(e) { setError(getErrorMessage(e)); load(); } };
  const done=tasks.filter(t=>t.completed); const totalHours=tasks.reduce((s,t)=>s+t.estimatedHours,0); const doneHours=done.reduce((s,t)=>s+t.estimatedHours,0); const progress=totalHours?Math.round(doneHours/totalHours*100):0;
  const title=useMemo(()=>new Date(`${date}T00:00:00`).toLocaleDateString("en-IN",{weekday:"long",day:"numeric",month:"long"}),[date]);
  return <main className="page today-page"><section className="today-hero"><div><p className="eyebrow">Today’s focus</p><h1>{title}</h1><p className="muted">One clear list. No hunting through subjects.</p></div><label className="date-picker">Jump to date<input type="date" value={date} onChange={e=>setDate(e.target.value)}/></label></section><section className="today-meter"><div><span>DAILY PULSE</span><strong>{done.length}/{tasks.length} tasks</strong></div><div className="big-progress"><span style={{width:`${progress}%`}}/></div><p>{doneHours} of {totalHours} focused hours complete</p></section>{error&&<div className="alert">{error}</div>}{loading?<div className="skeleton-card"/>:tasks.length===0?<section className="empty today-empty"><div className="empty-icon">○</div><h2>Your day has breathing room.</h2><p>Schedule tasks from a subject workspace and they’ll appear here.</p></section>:<section className="today-list">{tasks.map((task,index)=><article className={`today-task ${task.completed?"is-done":""}`} key={task.subtopicId} style={{"--i":index}}><button className={`check ${task.completed?"checked":""}`} onClick={()=>toggle(task)}>{task.completed?"✓":""}</button><div className="today-number">{String(index+1).padStart(2,"0")}</div><div className="today-task-copy"><span>{task.subjectName}</span><h2>{task.name}</h2></div><strong>{task.estimatedHours}h</strong></article>)}</section>}</main>;
}
