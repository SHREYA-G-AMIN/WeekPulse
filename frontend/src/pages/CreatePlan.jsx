import React, { useState } from "react";
import { createWeeklyPlan } from "../api/api";
import { useNavigate } from "react-router-dom";

const CreatePlan = () => {
  const [startDate, setStartDate] = useState("");
  const [endDate, setEndDate] = useState("");
  const [totalHours, setTotalHours] = useState("");
  const navigate = useNavigate();

  const handleSubmit = async (e) => {
    e.preventDefault();
    await createWeeklyPlan(startDate, endDate, totalHours, 1); // userId =1 for now
    navigate("/dashboard");
  };

  return (
    <div>
      <h2>Create Weekly Plan</h2>

      <input type="date" value={startDate} onChange={e=>setStartDate(e.target.value)} />
      <input type="date" value={endDate} onChange={e=>setEndDate(e.target.value)} />
      <input placeholder="Total Hours" value={totalHours} onChange={e=>setTotalHours(e.target.value)} />

      <button onClick={handleSubmit}>Create Plan</button>
    </div>
  );
};

export default CreatePlan;
