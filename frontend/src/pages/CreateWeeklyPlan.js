import React,{useState} from 'react';
import {useNavigate} from 'react-router-dom';
import { createWeeklyPlan } from '../api/api'; 
const CreateWeeklyPlan=()=>{
    const [weekStart,setWeekStart]=useState('');
    const [WeekEnd,setWeekEnd]=useState('');
    const [totalHours,setTotalHours]=useState('');
    const navigate=useNavigate();
    const userId=localStorage.getItem('userId');
    const handleSubmit= async () => {
        try{
            await createWeeklyPlan(userId,weekStart,WeekEnd,parseInt(totalHours));
            alert('Weekly Plan Created !');
            navigate('/dashboard');
        }catch(err){
            console.error(err);
            alert('Error creating plan');
        }

    };
    return (
        <div>
        <h2>Create Weekly Plan</h2>
        <input type="date" value={weekStart} onChange={e=> setWeekStart(e.target.value)}/>
        <input type="date" value={WeekEnd} onChange={e=> setWeekEnd(e.target.value)}/>
        <input type="number" placeholder="Total Hours" value={totalHours} onChange={e=> setTotalHours(e.target.value)}/>
        <button onClick={handleSubmit}>Create Plan</button>
        </div>
    );
};
export default CreateWeeklyPlan;