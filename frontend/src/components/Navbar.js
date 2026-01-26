import React from 'react';
import { Link, useNavigate } from 'react-router-dom';

const Navbar = () => {
  const navigate = useNavigate(); // ✅ define navigate
const handleLogout = () => {
  localStorage.removeItem("user");
  navigate("/login");
};

  return (
    <div style={{ padding: '10px', background: '#eee' }}>
      <button onClick={() => navigate(-1)}>Back</button>

      <Link to="/dashboard">Dashboard</Link> |{" "}
      <Link to="/create-plan">Create Weekly Plan</Link>
      <button onClick={handleLogout}>Logout</button>

    </div>
  );
};

export default Navbar;
