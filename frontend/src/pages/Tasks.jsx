import React, { useEffect, useState } from "react";
import { useParams } from "react-router-dom";
import { getSubtopicsBySubjectId, addSubtopic, completeSubtopic } from "../api/api";

const Tasks = () => {
  const { subjectId } = useParams();
  const [subtopics, setSubtopics] = useState([]);
  const [name, setName] = useState("");
  const [hours, setHours] = useState("");

  const fetchSubtopics = async () => {
    try {
      const res = await getSubtopicsBySubjectId(subjectId);
      setSubtopics(res.data);
    } catch (err) {
      console.error("Error fetching subtopics", err);
    }
  };

  useEffect(() => {
    fetchSubtopics();
  }, [subjectId]);

  const handleSubmit = async (e) => {
    e.preventDefault();

    const data = {
      subjectId: parseInt(subjectId),
      name: name,
      estimatedHours: parseInt(hours),
      completed: false
    };

    try {
      await addSubtopic(data);
      setName("");
      setHours("");
      fetchSubtopics();
    } catch (err) {
      console.error("Error adding subtopic", err);
    }
  };

  const toggleComplete = async (id, completed) => {
    try {
      await completeSubtopic(id, !completed);
      fetchSubtopics();
    } catch (err) {
      console.error("Error updating status", err);
    }
  };

  return (
    <div style={{ padding: "20px" }}>
      <h2>Subtopics / Tasks</h2>

      <form onSubmit={handleSubmit}>
        <input
          placeholder="Subtopic name"
          value={name}
          onChange={(e) => setName(e.target.value)}
          required
        />

        <input
          type="number"
          placeholder="Estimated hours"
          value={hours}
          onChange={(e) => setHours(e.target.value)}
          required
        />

        <button>Add Task</button>
      </form>

      <hr />

      {subtopics.length === 0 && <p>No tasks yet</p>}

      {subtopics.map((task) => (
        <div key={task.subtopicId}>
          <input
            type="checkbox"
            checked={task.completed}
            onChange={() => toggleComplete(task.subtopicId, task.completed)}
          />
          {task.name} ({task.estimatedHours} hrs)
        </div>
      ))}
    </div>
  );
};

export default Tasks;

