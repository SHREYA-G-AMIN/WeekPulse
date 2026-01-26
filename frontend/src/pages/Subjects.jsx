import React, { useEffect, useState } from "react";
import { useParams, Link } from "react-router-dom";
import { getSubjectsByPlanId, addSubject } from "../api/api";

const Subjects = () => {
  const { planId } = useParams();
  const [subjects, setSubjects] = useState([]);
  const [name, setName] = useState("");
  const [totalHours, setTotalHours] = useState("");

  const fetchSubjects = async () => {
    try {
      const res = await getSubjectsByPlanId(planId);
      setSubjects(res.data);
    } catch (err) {
      console.error("Error fetching subjects", err);
    }
  };

  useEffect(() => {
    fetchSubjects();
  }, [planId]);

  const handleSubmit = async (e) => {
    e.preventDefault();
    await addSubject(planId, name, totalHours);
    setName("");
    setTotalHours("");
    fetchSubjects();
  };

  return (
    <div>
      <h2>Subjects</h2>

      <form onSubmit={handleSubmit}>
        <input
          placeholder="Subject name"
          value={name}
          onChange={(e) => setName(e.target.value)}
        />
        <input
          placeholder="Total hours"
          type="number"
          value={totalHours}
          onChange={(e) => setTotalHours(e.target.value)}
        />
        <button type="submit">Add Subject</button>
      </form>

      <hr />

     {subjects.map((subject) => {
  const percent =
    subject.totalTasks === 0
      ? 0
      : Math.round((subject.completedTasks / subject.totalTasks) * 100);

  return (
    <div
      key={subject.subjectId}
      style={{
        border: "1px solid #ccc",
        padding: "10px",
        margin: "10px",
        borderRadius: "8px",
      }}
    >
      <Link to={`/tasks/${subject.subjectId}`}>
        <h3>{subject.name}</h3>
      </Link>

      <p>Total Hours: {subject.totalHours}</p>
      <p>
        Progress: {subject.completedTasks} / {subject.totalTasks} ({percent}%)
      </p>

      <div
        style={{
          width: "100%",
          background: "#eee",
          height: "15px",
          borderRadius: "6px",
        }}
      >
        <div
          style={{
            width: `${percent}%`,
            background: "green",
            height: "100%",
            borderRadius: "6px",
          }}
        ></div>
      </div>
    </div>
  );
})}

    </div>
  );
};

export default Subjects;
