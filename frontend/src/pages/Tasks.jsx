import React, { useEffect, useState } from "react";
import { useParams } from "react-router-dom";
import { getSubtopicsBySubjectId, addSubtopic,deleteSubtopic } from "../api/api";

const Tasks = () => {
  const { subjectId } = useParams();

  const [subtopics, setSubtopics] = useState([]);
  const [name, setName] = useState("");
  const [estimatedHours, setEstimatedHours] = useState("");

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
        <div key={task.subtopicId}>
          {task.name} ({task.estimatedHours} hrs)
        </div>
      ))}
    </div>
  );
};

export default Tasks;



