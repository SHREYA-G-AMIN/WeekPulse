import React, { useEffect, useState } from "react";
import { useParams, Link } from "react-router-dom";
import { getSubjectsWithProgress, addSubject } from "../api/api";

const Subjects = () => {
  const { planId } = useParams();
  const [subjects, setSubjects] = useState([]);
  const [name, setName] = useState("");
  const [totalHours, setTotalHours] = useState("");

  const fetchSubjects = async () => {
  try {
    const res = await getSubjectsWithProgress(planId);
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

    const data = {
      planId: parseInt(planId),
      name: name,
      totalHours: parseInt(totalHours),
    };

    try {
      await addSubject(data);
      setName("");
      setTotalHours("");
      fetchSubjects();
    } catch (err) {
      console.error("Error adding subject", err);
    }
  };

  return (
    <div style={{ padding: "20px" }}>
      <h2>Subjects</h2>

      {/* Add Subject */}
      <form onSubmit={handleSubmit}>
        <input
          placeholder="Subject name"
          value={name}
          onChange={(e) => setName(e.target.value)}
          required
        />

        <input
          type="number"
          placeholder="Total hours"
          value={totalHours}
          onChange={(e) => setTotalHours(e.target.value)}
          required
        />

        <button>Add Subject</button>
      </form>

      <hr />

      {/* Subject List */}
      {subjects.map((subject) => {
  const percent =
    subject.totalHours === 0
      ? 0
      : Math.round((subject.completedHours / subject.totalHours) * 100);

  return (
    <div key={subject.subjectId} style={{ marginBottom: "15px" }}>
      <h3>{subject.name}</h3>
      <Link to={`/tasks/${subject.subjectId}`}>
        <strong>{subject.name}</strong>
      </Link>

      <p>
        {subject.completedHours} / {subject.totalHours} hrs ({percent}%)
      </p>

      <div style={{ width: "100%", background: "#ddd", height: "10px" }}>
        <div
          style={{
            width: `${percent}%`,
            background: "green",
            height: "10px",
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


