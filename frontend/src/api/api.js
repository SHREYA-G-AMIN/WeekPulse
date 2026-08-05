import axios from "axios";

export const api = axios.create({
  baseURL: process.env.REACT_APP_API_URL || "http://localhost:7070",
  headers: { "Content-Type": "application/json" },
  timeout: 10000,
});
api.interceptors.request.use((config) => {
  const token = localStorage.getItem("token");
  if (token) config.headers.Authorization = `Bearer ${token}`;
  return config;
});
api.interceptors.response.use(response => response, error => {
  if (error.response?.status === 401 && localStorage.getItem("token")) {
    localStorage.removeItem("user"); localStorage.removeItem("token");
    window.location.assign("/login");
  }
  return Promise.reject(error);
});

export const signupUser = (data) => api.post("/user/signup", data);
export const loginUser = (email, password) => api.post("/user/login", { email, password });
export const forgotPassword = email => api.post("/user/forgot-password", { email });
export const resetPassword = (token,password) => api.post("/user/reset-password", { token,password });
export const createWeeklyPlan = (plan) => api.post("/weekly-plan", plan);
export const getWeeklyPlans = (userId) => api.get(`/weekly-plan/${userId}`);
export const deleteWeeklyPlan = (planId, userId) => api.delete(`/weekly-plan/${planId}`, { params: { userId } });
export const updateWeeklyPlan = (planId, plan) => api.put(`/weekly-plan/${planId}`, plan);
export const addSubject = (subject) => api.post("/subjects", subject);
export const getSubjects = (planId) => api.get(`/subjects/${planId}`);
export const deleteSubject = (subjectId) => api.delete(`/subjects/${subjectId}`);
export const updateSubject = (subjectId, subject) => api.put(`/subjects/${subjectId}`, subject);
export const getSubtopics = (subjectId) => api.get(`/subtopics/${subjectId}`);
export const addSubtopic = (task) => api.post("/subtopics", task);
export const updateSubtopic = (id, completed, userId) => api.put(`/subtopics/${id}`, { completed }, { params: { userId } });
export const editSubtopic = (id, task) => api.put(`/subtopics/${id}`, task);
export const deleteSubtopic = (id) => api.delete(`/subtopics/${id}`);
export const getStreak = (userId) => api.get(`/streak/${userId}`);
export const getTodayTasks = (date) => api.get("/today", { params: { date } });
export const getWeeklyReview = (planId) => api.get(`/weekly-review/${planId}`);
export const saveWeeklyReflection = (planId, reflection) => api.put(`/weekly-review/${planId}`, { reflection });
export const logoutUser = () => api.post("/user/logout");

export const getErrorMessage = (error) =>
  error?.response?.data?.message || (error?.code === "ECONNABORTED" ? "The server took too long to respond." : "Unable to connect to WeekPulse.");
