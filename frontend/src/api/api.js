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


// ================= SUBTOPIC APIs =================

// Add subtopic
export const addSubtopic = (subtopic) => {
  return api.post("/subtopic", subtopic);
};

// Get subtopics by subjectId
export const getSubtopicsBySubjectId = (subjectId) => {
  return api.get(`/subtopic/${subjectId}`);
};

// Complete subtopic
export const completeSubtopic = (subtopicId, completed) => {
  return api.put(`/subtopic/complete/${subtopicId}?completed=${completed}`);
};



// ================= TASK APIs (optional later) =================

export const completeTask = (taskId, userId) => {
  return api.put(`/task/complete/${taskId}?userId=${userId}`);
};


// ================= STREAK APIs (optional later) =================

export const updateStreak = (userId) => {
  return api.post(`/streak/${userId}`);
};
