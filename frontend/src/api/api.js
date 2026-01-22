import axios from 'axios';
const BASE_URL='http://localhost:7070';
export const api=axios.create({
    baseURL:BASE_URL,
    headers:{
        'Content-Type':'application/json',
    },
});
//User APIs
export const loginUser=(email,pssword)=>
    api.post('/user/login',{email,password});

export const signupUser=(name,email,password)=>
    api.post('/user/sigup',{name,email,password});

//Weekly Plan APIs
export const createWeeklyPlan=(userId,weekStart,weekEnd,totalHours)=>
    api.post('/weekly-plan',{userId,weekStart,weekEnd,totalHours});

export const getWeeklyPlans=(userId)=>
    api.get(`/weekly-plan/${userId}`);

//Subjects and Subtopics 
export const addSubject=(planId,name,totalHours)=>
    api.post('/subject',{planId,name,totalHours});
export const addSubttopic=(subjectId,name,estimatedHours)=>
    api.post('/subtopic',{subjectId,name,estimatedHours});

//Tasks
export const completeTask=(taskId,userId)=>
    api.put(`/task/complete/${taskId}`,null,{params:{userId}});

//Streaks
export const updateStreak=(userId)=>
    api.post(`/streak/${userId}`);