import React, { useEffect, useState } from "react";
import { useParams, Link } from "react-router-dom";
import { getSubjectsWithProgress, addSubject,deleteSubject } from "../api/api";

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
  const handleDelete = async (subjectId) => {
  if (!window.confirm("Delete this subject?")) return;

  try {
    await deleteSubject(subjectId);
    fetchSubjects();
  } catch (err) {
    console.error("Delete failed", err);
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
      {subjects.length === 0 && <p>No subjects yet</p>}

      {subjects.map((subject) => {
        const percent =
          subject.totalHours === 0
            ? 0
            : Math.round(
                (subject.completedHours / subject.totalHours) * 100
              );

        return (
          <div key={subject.subjectId} style={{ marginBottom: "20px" }}>
            <Link to={`/tasks/${subject.subjectId}`}>
              <strong>{subject.name}</strong>
            </Link>

            <p>
              {subject.completedHours} / {subject.totalHours} hrs ({percent}%)
            </p>

            <div
              style={{
                width: "300px",
                height: "10px",
                backgroundColor: "#ddd",
                borderRadius: "5px",
              }}
            >
              <div
                style={{
                  width: `${percent}%`,
                  height: "10px",
                  backgroundColor: "green",
                  borderRadius: "5px",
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



