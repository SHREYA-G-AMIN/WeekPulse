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

  const logout = () => {
    localStorage.removeItem("user");
    navigate("/login");
  };

  return (
    <div style={{ padding: "20px" }}>
      
      <h3>Welcome {user?.name} 👋</h3>

      <button onClick={() => navigate("/create-plan")}>
       + Create New Weekly Plan
      </button>

      <button onClick={logout} style={{ marginLeft: "10px" }}>
        Logout
      </button>

      <hr />
      <h3>Your Weekly Plans</h3>

      {plans.length === 0 ? (
        <p>No weekly plans yet. Create one!</p>
      ) : (
        plans.map((plan) => (
          <div key={plan.planId} style={{border: "1px solid #ccc",
            borderRadius: "8px",
            padding: "15px",
            marginBottom: "10px",
            cursor: "pointer",
              }}
              onClick={() => navigate(`/subjects/${plan.planId}`)}>
            <h4>
            {plan.weekStart} → {plan.weekEnd}
          </h4>
          <p>Total Hours: {plan.totalHours}</p>

          </div>
        ))
      )}
    </div>
  );
};

export default Dashboard;




