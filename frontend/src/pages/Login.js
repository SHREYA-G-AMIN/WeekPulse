import React, { useState } from "react";
import { loginUser } from "../api/api";
import { useNavigate } from "react-router-dom";
import { Link } from "react-router-dom";

const Login = () => {
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");
  const navigate = useNavigate();

  const handleLogin = async (e) => {
  e.preventDefault();
  try {
    const res = await loginUser(email, password);
    console.log(res.data);

    // ✅ Save user in localStorage
    localStorage.setItem("user", JSON.stringify(res.data));

    navigate("/dashboard");
  } catch (err) {
    console.error("Login failed", err);
    alert("Invalid credentials");
  }
};


  return (
    <div>
      <h2>Login</h2>

      <form onSubmit={handleLogin}>
        <input
          type="email"
          placeholder="Email"
          value={email}
          onChange={(e) => setEmail(e.target.value)}
        />

        <input
          type="password"
          placeholder="Password"
          value={password}
          onChange={(e) => setPassword(e.target.value)}
        />

        <button type="submit">Login</button>
        
    <p>
      New user? <Link to="/signup">Signup here</Link>
    </p>
      </form>
    </div>
  );
};

export default Login;

