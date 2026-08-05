/* eslint-disable react-hooks/exhaustive-deps */
import { useEffect, useState } from "react";
import { useLocation, useNavigate, useParams } from "react-router-dom";
import { addSubject, deleteSubject, getErrorMessage, getSubjects, updateSubject } from "../api/api";

export default function Subjects() {
  const { planId } = useParams(); const navigate = useNavigate(); const { state } = useLocation();
  const [subjects,setSubjects]=useState([]); const [form,setForm]=useState({name:"",totalHours:""});
  const [error,setError]=useState(""); const [loading,setLoading]=useState(true); const [editing,setEditing]=useState(null);
  const load=async()=>{try{setSubjects((await getSubjects(planId)).data);}catch(e){setError(getErrorMessage(e));}finally{setLoading(false);}};
  useEffect(()=>{load();},[planId]);
  const add=async e=>{e.preventDefault();setError("");try{await addSubject({planId:Number(planId),name:form.name,totalHours:Number(form.totalHours)});setForm({name:"",totalHours:""});load();}catch(err){setError(getErrorMessage(err));}};
  const remove=async id=>{if(!window.confirm("Delete this subject and its tasks?"))return;try{await deleteSubject(id);load();}catch(err){setError(getErrorMessage(err));}};
  const save=async()=>{try{await updateSubject(editing.id,{name:editing.name,totalHours:Number(editing.totalHours)});setEditing(null);load();}catch(err){setError(getErrorMessage(err));}};
  const total=subjects.reduce((sum,s)=>sum+s.totalHours,0); const completed=subjects.reduce((sum,s)=>sum+s.completedHours,0); const overall=total?Math.min(100,Math.round(completed/total*100)):0;
  return <main className="page">
    <button className="back-link" onClick={()=>navigate("/dashboard")}>← All weekly plans</button>
    <section className="hero-row compact"><div><p className="eyebrow">Weekly plan</p><h1>{state?.plan?`${state.plan.weekStart} — ${state.plan.weekEnd}`:"Plan your subjects"}</h1><p className="muted">{completed} of {total} planned hours completed</p></div><div className="ring" style={{"--progress":`${overall*3.6}deg`}}><span>{overall}%</span></div></section>
    <div className="overall-track"><span style={{width:`${overall}%`}}/></div>{error&&<div className="alert">{error}</div>}
    <section className="two-column"><div><div className="section-head"><div><p className="eyebrow">Focus areas</p><h2>Subjects</h2></div><button className="review-link" onClick={()=>navigate(`/review/${planId}`)}>Open weekly review →</button></div>
      {loading?<div className="skeleton-card"/>:subjects.length===0?<div className="empty compact-empty"><h3>No subjects yet</h3><p>Add the areas you want to focus on this week.</p></div>:<div className="subject-list">{subjects.map(s=>{const percent=s.totalHours?Math.min(100,Math.round(s.completedHours/s.totalHours*100)):0;return <article className="subject-card" key={s.subjectId}>
        <button className="subject-main" onClick={()=>navigate(`/tasks/${s.subjectId}`,{state:{subject:s}})}><div className="subject-title"><span className="subject-dot"/><div><h3>{s.name}</h3><p>{s.completedHours} / {s.totalHours} hours</p></div></div><strong>{percent}%</strong></button><div className="progress"><span style={{width:`${percent}%`}}/></div>
        <div className={`subject-actions ${editing?.id===s.subjectId?"editing-subject":""}`}>{editing?.id===s.subjectId?<><input className="mini-input name-input" aria-label="Subject name" value={editing.name} onChange={e=>setEditing({...editing,name:e.target.value})}/><input className="mini-input" aria-label="Planned hours" type="number" min="1" value={editing.totalHours} onChange={e=>setEditing({...editing,totalHours:e.target.value})}/><button className="text-button" onClick={save}>Save</button><button className="text-button" onClick={()=>setEditing(null)}>Cancel</button></>:<><button className="text-button" onClick={()=>setEditing({id:s.subjectId,name:s.name,totalHours:s.totalHours})}>Edit</button><button className="text-button danger-text" onClick={()=>remove(s.subjectId)}>Delete</button><button className="text-button push" onClick={()=>navigate(`/tasks/${s.subjectId}`,{state:{subject:s}})}>View tasks →</button></>}</div>
      </article>})}</div>}</div>
      <aside><form className="side-card" onSubmit={add}><p className="eyebrow">Add focus area</p><h2>New subject</h2><label>Subject name<input required value={form.name} onChange={e=>setForm({...form,name:e.target.value})} placeholder="e.g. Data Structures"/></label><label>Planned hours<input required type="number" min="1" value={form.totalHours} onChange={e=>setForm({...form,totalHours:e.target.value})} placeholder="e.g. 6"/></label><button className="primary full">Add subject</button></form></aside>
    </section>
  </main>;
}
