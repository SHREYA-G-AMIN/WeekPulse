import React, { useEffect, useState } from "react";
import { useParams } from "react-router-dom";
import { getSubtopicsBySubjectId, addSubtopic,deleteSubtopic,completeSubtopic,updateTaskStatus } from "../api/api";

const Tasks = () => {
  const { subjectId } = useParams();
  const [subtopics, setSubtopics] = useState([]);
  const [name, setName] = useState("");
  const [estimatedHours, setEstimatedHours] = useState("");
const [tasks, setTasks] = useState([]);

  useEffect(() => {
    if (subjectId) {
      fetchSubtopics();
    }
  }, [subjectId]);

  const fetchSubtopics = async () => {
    try {
      const res = await getSubtopicsBySubjectId(subjectId);
      setSubtopics(res.data);
    } catch (err) {
      console.error("Error fetching subtopics", err);
    }
  };
  const handleCheckbox = async (taskId, completed) => {
    try {
      await updateTaskStatus(taskId, completed);
      fetchSubtopics(); // refresh list
    } catch (err) {
      console.error("Error updating task", err);
    }
  };

  const handleSubmit = async (e) => {
  e.preventDefault();

  console.log("subjectId:", subjectId);
  console.log("name:", name);
  console.log("estimatedHours:", estimatedHours);

  await addSubtopic(subjectId, name, estimatedHours);

  setName("");
  setEstimatedHours("");
  fetchSubtopics();
};
 const toggleComplete = async (id, completed) => {
  try{
    await completeSubtopic(id, !completed);
    fetchSubtopics();
  }catch(err){
    console.error("Error updating task",err);
  }
  };

const handleDelete = async (id) => {
  if (!window.confirm("Delete this task?")) return;

  try {
    await deleteSubtopic(id);
    fetchSubtopics();
  } catch (err) {
    console.error("Delete failed", err);
  }
};


  return (
    <div style={{ padding: "20px" }}>
      <h2>Tasks</h2>

      <form onSubmit={handleSubmit}>
        <input
          placeholder="Task name"
          value={name}
          onChange={(e) => setName(e.target.value)}
          required
        />

        <input
          type="number"
          placeholder="Estimated hours"
          value={estimatedHours}
          onChange={(e) => setEstimatedHours(e.target.value)}
          required
        />

        <button>Add Task</button>
      </form>

      <hr />
{subtopics.length === 0 && <p>No tasks yet</p>}
 {subtopics.map((task) => (
        <div key={task.subtopicId} style={{ marginBottom: "10px" }}>
          <input
            type="checkbox"
            checked={task.completed}
            onChange={() => toggleComplete(task.subtopicId, task.completed)}
          />

          <span style={{ marginLeft: "8px",
            textDecoration: task.completed ? "line-through" : "none"
           }}>
            {task.name} ({task.estimatedHours} hrs)
          </span>

          <button
            onClick={() => handleDelete(task.subtopicId)}
            style={{
              marginLeft: "10px",
              background: "red",
              color: "white",
              border: "none",
              cursor: "pointer",
            }}
          >
            Delete
          </button>
        </div>
      ))}
    </div>
  );

};

export default Tasks;



