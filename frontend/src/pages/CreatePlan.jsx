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

  const storedUser = localStorage.getItem("user");

  if (!storedUser) {
    alert("Please login again.");
    navigate("/login");
    return;
  }

  const user = JSON.parse(storedUser);

  const planData = {
    userId: user.user_id,   // ✅ correct field
    weekStart: startDate,
    weekEnd: endDate,
    totalHours: parseInt(totalHours)
  };

  try {
    await createWeeklyPlan(planData);
    alert("Plan created successfully");
    navigate("/dashboard");
  } catch (err) {
    console.error(err);
    alert("Error creating plan");
  }
};


  return (
    <div>
      <h2>Create Weekly Plan</h2>

      <input
        type="date"
        value={startDate}
        onChange={(e) => setStartDate(e.target.value)}
      />

      <input
        type="date"
        value={endDate}
        onChange={(e) => setEndDate(e.target.value)}
      />

      <input
        placeholder="Total Hours"
        value={totalHours}
        onChange={(e) => setTotalHours(e.target.value)}
      />

      <button onClick={handleSubmit}>Create Plan</button>
    </div>
  );
};

export default CreatePlan;

