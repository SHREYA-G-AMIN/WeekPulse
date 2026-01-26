import React, { useState } from "react";
import { createWeeklyPlan } from "../api/api";
import { useNavigate } from "react-router-dom";

const CreateWeeklyPlan = () => {
  const [weekStart, setWeekStart] = useState("");
  const [weekEnd, setWeekEnd] = useState("");
  const [totalHours, setTotalHours] = useState("");
  const navigate = useNavigate();

  const user = JSON.parse(localStorage.getItem("user")); // from login

  const handleSubmit = async (e) => {
    e.preventDefault();

    const plan = {
      userId: user.userId,
      weekStart: weekStart,
      weekEnd: weekEnd,
      totalHours: parseInt(totalHours),
    };

    console.log("Sending plan:", plan);

    try {
      await createWeeklyPlan(plan);
      alert("Weekly plan created!");
      navigate("/dashboard");
    } catch (err) {
      console.error(err);
      alert("Failed to create weekly plan");
    }
  };

  return (
    <div>
      <h2>Create Weekly Plan</h2>

      <input
        type="date"
        value={weekStart}
        onChange={(e) => setWeekStart(e.target.value)}
      />

      <input
        type="date"
        value={weekEnd}
        onChange={(e) => setWeekEnd(e.target.value)}
      />

      <input
        type="number"
        placeholder="Total Hours"
        value={totalHours}
        onChange={(e) => setTotalHours(e.target.value)}
      />

      <button onClick={handleSubmit}>Create Plan</button>
    </div>
  );
};

export default CreateWeeklyPlan;
