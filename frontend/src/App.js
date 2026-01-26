
import React from 'react';
import {BrowserRouter as Router,Routes,Route} from 'react-router-dom';
import Login from './pages/Login';
import Dashboard from './pages/Dashboard';
import CreateWeeklyPlan from './pages/CreateWeeklyPlan';
import Subjects from './pages/Subjects';
import Tasks from './pages/Tasks';
import Navbar from './components/Navbar';
import Signup from "./pages/Signup";


function App() {
  return (
    <Router>
      <Navbar/>
      <Routes>
        <Route path="/" element={<Login/>}/>
        <Route path="/dashboard" element={<Dashboard/>}/>
        <Route path="/create-plan" element={<CreateWeeklyPlan/>}/>
        <Route path="/subjects/:planId" element={<Subjects/>}/>
        <Route path="/tasks/:userId" element={<Tasks/>}/>
        <Route path="/login" element={<Login />} />
        <Route path="/signup" element={<Signup />} />
        <Route path="/tasks/:subjectId" element={<Tasks />} />


      </Routes>
    </Router>
  );
}

export default App;
