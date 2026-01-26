import React,{ useEffect, useState} from 'react';
import { completeTask } from '../api/api';

const Tasks=()=>{
    
    const [tasks,setTasks]=useState([]);
    const userId=localStorage.getItem('userId');
    useEffect(()=>{
//Fetch 
    },[]);
    const handleComplete=async(taskId)=>{
        try{
            await completeTask(taskId,userId);
            alert('Task completed!');
            setTasks(tasks.filter(t=>t.taskId !== taskId));
        }catch(err){
            console.error(err);
            alert('Error completing task');
        }
    };
    return (
        <div>
            <h2>Your Tasks</h2>
            {tasks.map(task=>(
                <div key={task.taskId}>
                    {task.name}|{task.hours}h2<button onClick={()=>handleComplete(task.taskId)}>Complete</button>
                    </div>
            ))}
        </div>
    );
    return <h2>Tasks Pages</h2>
};
export default Tasks;