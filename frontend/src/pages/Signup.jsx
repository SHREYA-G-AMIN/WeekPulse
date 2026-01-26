import React, { useState } from "react";
import { signupUser } from "../api/api";
import { useNavigate } from "react-router-dom";

const Signup = () => {
  const [name, setName] = useState("");       // ✅ add name
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");
  const navigate = useNavigate();

  const handleSignup = async () => {
    const userData = {
      name: name,
      email: email,
      passwordHash: password   // ✅ must be passwordHash
    };

    await signupUser(userData);
    navigate("/login");
  };

  return (
    <div>
      <h2>Signup</h2>

      <input placeholder="Name" value={name} onChange={e => setName(e.target.value)} />
      <input placeholder="Email" value={email} onChange={e => setEmail(e.target.value)} />
      <input placeholder="Password" type="password" value={password} onChange={e => setPassword(e.target.value)} />

      <button onClick={handleSignup}>Signup</button>
    </div>
  );
};

export default Signup;
