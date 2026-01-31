import axios from "axios";

const BASE_URL = "http://localhost:7070";

export const api = axios.create({
  baseURL: BASE_URL,
  headers: {
    "Content-Type": "application/json",
  },
});


// ================= USER APIs =================

// Signup
export const signupUser = (userData) => {
  return api.post("/user/signup", userData);
};

// Login
export const loginUser = (email, password) => {
  return api.post("/user/login", {
    email: email,
    passwordHash: password,
  });
};


// ================= WEEKLY PLAN APIs =================

// Create weekly plan
export const createWeeklyPlan = (plan) => {
  return api.post("/weekly-plan", plan);
};

// Get weekly plans by userId
export const getWeeklyPlans = (userId) => {
  return api.get(`/weekly-plan/${userId}`);
};


// ================= SUBJECT APIs =================

// Add subject
export const addSubject = (subject) => {
  return api.post("/subject", subject);
};

// Get subjects by planId
export const getSubjectsByPlanId = (planId) => {
  return api.get(`/subject/${planId}`);
};
export const getSubjectsWithProgress = (planId) =>
  axios.get(`http://localhost:7070/subjects/progress/${planId}`);
export const deleteSubject = (subjectId) =>
  api.delete(`${BASE_URL}/subjects/${subjectId}`);
export const updateSubjectHours = (subjectId, totalHours) =>
  axios.put(`${BASE_URL}/subjects/${subjectId}?totalHours=${totalHours}`);



// ================= SUBTOPIC APIs =================

// Add subtopic
export const getSubtopicsBySubjectId = (subjectId) =>
  axios.get(`${BASE_URL}/subtopic/${subjectId}`);

export const addSubtopic = (subjectId, name, estimatedHours) =>
  axios.post(`${BASE_URL}/subtopic`, {
    subjectId: parseInt(subjectId),
    name: name,
    estimatedHours: parseInt(estimatedHours),
    completed: false
  });

export const completeSubtopic = (id, completed) => {
 return axios.put(`http://localhost:7070/subtopic/${id}?completed=${completed}`);
};


// ================= TASK APIs (optional later) =================

export const completeTask = (taskId, userId) => {
  return api.put(`/task/complete/${taskId}?userId=${userId}`);
};
export const updateTaskStatus = (taskId, completed) => {
  return axios.put(`http://localhost:7070/tasks/${taskId}`, null, {
    params: { completed }
  });
};


// ================= STREAK APIs (optional later) =================

export const updateStreak = (userId) => {
  return api.post(`/streak/${userId}`);
};


export const deleteSubtopic = (subtopicId) =>
  api.delete(`${BASE_URL}/subtopic/${subtopicId}`);


