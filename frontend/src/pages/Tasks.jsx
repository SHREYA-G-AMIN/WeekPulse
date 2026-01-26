import React, { useEffect, useState } from "react";
import { useParams } from "react-router-dom";
import { getSubtopicsBySubjectId, addSubtopic, completeSubtopic } from "../api/api";

const Tasks = () => {
  const { subjectId } = useParams();
  const [subtopics, setSubtopics] = useState([]);
  const [name, setName] = useState("");

  const fetchSubtopics = async () => {
    const res = await getSubtopicsBySubjectId(subjectId);
    setSubtopics(res.data);
  };

  useEffect(() => {
    fetchSubtopics();
  }, [subjectId]);

  const handleSubmit = async (e) => {
    e.preventDefault();
    await addSubtopic(subjectId, name);
    setName("");
    fetchSubtopics();
  };

  const toggleComplete = async (id, completed) => {
    await completeSubtopic(id, !completed);
    fetchSubtopics();
  };

  return (
    <div>
      <h2>Tasks</h2>

      <form onSubmit={handleSubmit}>
        <input
          value={name}
          onChange={(e) => setName(e.target.value)}
          placeholder="New task"
        />
        <button>Add</button>
      </form>

      <hr />

      {subtopics.map(task => (
        <div key={task.subtopicId}>
          <input
            type="checkbox"
            checked={task.completed}
            onChange={() => toggleComplete(task.subtopicId, task.completed)}
          />
          {task.name}
        </div>
      ))}
    </div>
  );
};

export default Tasks;
