import React, { useEffect, useState } from "react";
import { getWeeklyPlans } from "../api/api";
import { useNavigate } from "react-router-dom";

const Dashboard = () => {
  const [plans, setPlans] = useState([]);
  const navigate = useNavigate();

  const user = JSON.parse(localStorage.getItem("user"));

  useEffect(() => {
    if (!user) {
      navigate("/login");
      return;
    }

    fetchPlans();
  }, []);

  const fetchPlans = async () => {
    try {
      const res = await getWeeklyPlans(user.userId);
      setPlans(res.data);
    } catch (err) {
      console.error("Error fetching plans", err);
    }
  };

  return (
    <div>
      <h2>Dashboard</h2>
      <h3>Welcome {user?.name}</h3>

      <button onClick={() => navigate("/create-plan")}>
        Create New Weekly Plan
      </button>

      <hr />

      {plans.length === 0 ? (
        <p>No weekly plans yet.</p>
      ) : (
        plans.map((plan) => (
          <div key={plan.planId} style={{ border: "1px solid gray", padding: "10px", margin: "10px" }}>
            <p><b>Start:</b> {plan.weekStart}</p>
            <p><b>End:</b> {plan.weekEnd}</p>
            <p><b>Total Hours:</b> {plan.totalHours}</p>
            <button onClick={() => navigate(`/subjects/${plan.planId}`)}>
  View Subjects
</button>

          </div>
        ))
      )}
    </div>
  );
};

export default Dashboard;




