import React, { useState } from "react";
import { signupUser } from "../api/api";
import { useNavigate } from "react-router-dom";

const Signup = () => {
  const [email,setEmail] = useState("");
  const [password,setPassword] = useState("");
  const navigate = useNavigate();

  const handleSignup = async () => {
    await signupUser(email,password);
    navigate("/login");
  };

  return (
    <div>
      <h2>Signup</h2>

      <input placeholder="Email" value={email} onChange={e=>setEmail(e.target.value)} />
      <input placeholder="Password" type="password" value={password} onChange={e=>setPassword(e.target.value)} />

      <button onClick={handleSignup}>Signup</button>
    </div>
  );
};

export default Signup;
