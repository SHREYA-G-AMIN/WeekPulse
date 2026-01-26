import axios from 'axios';

const BASE_URL = 'http://localhost:7070';

export const api = axios.create({
  baseURL: BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

// User APIs
export const loginUser = (email, password) =>
  api.post('/user/login', { email:email, passwordHash:password });

export const signupUser = (userData) => {
  return axios.post("http://localhost:7070/user", userData, {
    headers: {
      "Content-Type": "application/json"
    }
  });
};

// Weekly Plan APIs
export const createWeeklyPlan = (plan) =>
  api.post('/weekly-plan', plan);

export const getWeeklyPlans = (userId) =>
  api.get(`/weekly-plan/${userId}`);

// Subjects
export const getSubjectsByPlanId = (planId) =>
  api.get(`/subject/plan/${planId}`);

export const addSubject = (planId, name, totalHours) => {
  return axios.post("http://localhost:7070/subject", {
    planId,
    name,
    totalHours
  });
};

export const getSubtopicsBySubjectId = (subjectId) =>
  api.get(`/subtopic/${subjectId}`);

export const addSubtopic = (subjectId, name, estimatedHours) =>
  api.post('/subtopic', { subjectId, name, estimatedHours });




// Tasks
export const completeTask = (taskId, userId) =>
  api.put(`/task/complete/${taskId}`, null, { params: { userId } });

// Streaks
export const updateStreak = (userId) =>
  api.post(`/streak/${userId}`);

export const completeSubtopic = (subtopicId, completed) =>
  api.put(`/subtopic/complete/${subtopicId}?completed=${completed}`, null, { params: { completed } });