import React, { useEffect, useState } from "react";
import { useParams, Link } from "react-router-dom";
import {
  getSubjectsWithProgress,
  addSubject,
  deleteSubject,
  updateSubjectHours
} from "../api/api";

const Subjects = () => {
  const { planId } = useParams();

  const [subjects, setSubjects] = useState([]);
  const [name, setName] = useState("");
  const [totalHours, setTotalHours] = useState("");
  const [editId, setEditId] = useState(null);
const [editHours, setEditHours] = useState("");


  // Fetch subjects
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

  // Add subject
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

  // Delete subject
  const handleDelete = async (subjectId) => {
    if (!window.confirm("Are you sure you want to delete this subject?")) return;

    try {
      await deleteSubject(subjectId);
      fetchSubjects();
    } catch (err) {
      console.error("Error deleting subject", err);
    }
  };
//Update subject hours 
const handleUpdate = async (subjectId) => {
  try{
  await updateSubjectHours(subjectId, editHours);
  setEditId(null);
  setEditHours("");
  fetchSubjects();
  }catch(err){
    console.error("Error updating subject",err);
  }
};

//==============================================================
  return (
    <div style={{ padding: "20px" }}>
      <h2>Subjects</h2>

      {/* Add Subject Form */}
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

        <button type="submit">Add Subject</button>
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
          <div
            key={subject.subjectId}
            style={{
              border: "1px solid #ccc",
              padding: "10px",
              marginBottom: "15px",
              borderRadius: "5px",
            }}
          >
            <Link to={`/tasks/${subject.subjectId}`}>
              <strong>{subject.name}</strong>
            </Link>

            <p>
              {subject.completedHours} / {subject.totalHours} hrs ({percent}%)
            </p>

            {/* Progress bar */}
            <div
              style={{
                width: "300px",
                height: "10px",
                backgroundColor: "#ddd",
                borderRadius: "5px",
                marginBottom: "8px",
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

            {/* Edit Hours */}
{editId === subject.subjectId ? (
  <>
    <input
      type="number"
      value={editHours}
      onChange={(e) => setEditHours(e.target.value)}
      style={{ marginRight: "8px" }}
    />
    <button onClick={() => handleUpdate(subject.subjectId)}>Save</button>
    <button onClick={() => setEditId(null)}>Cancel</button>
  </>
) : (
  <>
  <p>
      {subject.completedHours} / {subject.totalHours} hrs ({percent}%)
    </p>

  <button
    onClick={() => {
      setEditId(subject.subjectId);
      setEditHours(subject.totalHours);
    }}
    style={{
      marginRight: "10px",
      backgroundColor: "orange",
      color: "white",
      border: "none",
      padding: "5px 10px",
      cursor: "pointer",
      width: `${percent}%`,
      transition: "width 0.5s ease"
    }}
  >
    Edit Hours
  </button>
  </>
)}

{/* Delete button */}
<button
  onClick={() => handleDelete(subject.subjectId)}
  style={{
    backgroundColor: "red",
    color: "white",
    border: "none",
    padding: "5px 10px",
    cursor: "pointer",
  }}
>
  Delete
</button>

          </div>
        );
      })}
    </div>
  );
};

export default Subjects;
