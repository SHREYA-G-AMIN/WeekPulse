import React,{useState} from 'react';
import {useNavigate} from 'react-router-dom';
import {loginUser} from '../api/api';
const Login=()=>{
    const [email,setEmail]=useState('');
    const [password,setPassword]=useState('');
    const navigate = useNavigate();

    const handleLogin=async()=>{
        try{
            const res=await loginUser(email,password);
            alert('Login Successful!');
            localStorage.setItem('userId',res.data.userId);
            navigate('/dashboard');
        }catch(err){
            alert('Login Failed. Please check your credentials.');
            console.error(err);
        }
    };
    return(
        <div>
            <h2>Login</h2>
            <input placeholder="Email" value={email} onCHarge={e=>setEmail(e.target.value)}/>
            <input placeholder="Password" type="password" value={password} onChange={e=> setPassword(e.target.value)}/>
            <button onClick={handleLogin}>Login</button>
        </div>
    );
};
export default Login;
