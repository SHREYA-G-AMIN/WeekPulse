import React, { useEffect, useState } from "react";
import { getWeeklyPlans } from "../api/api";

const Dashboard = () => {
  const [plans, setPlans] = useState([]);
  const userId = localStorage.getItem("userId");

  useEffect(() => {
    const fetchPlans = async () => {
      try {
        const res = await getWeeklyPlans(userId);
        console.log("API Response:", res.data); // 👈 debug
        setPlans(res.data || []);
      } catch (err) {
        console.error("Error fetching plans", err);
      }
    };

    if (userId) fetchPlans();
  }, [userId]);

  return (
    <div>
      <h2>Dashboard</h2>

      {plans.length === 0 ? (
        <p>No plans found</p>
      ) : (
        plans.map((plan) => (
          <div key={plan.planId}>
            <p>
  Week: {plan.weekStart.join("-")} → {plan.weekEnd.join("-")}
</p>

            <p>Total Hours: {plan.totalHours}</p>
          </div>
        ))
      )}
    </div>
  );
};

export default Dashboard;



