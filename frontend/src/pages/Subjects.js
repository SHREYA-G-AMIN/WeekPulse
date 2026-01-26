import React, { useEffect, useState } from "react";
import { useParams } from "react-router-dom";
import { addSubject, getSubjectsByPlanId } from "../api/api";

const Subjects = () => {
  const { planId } = useParams();   // 👈 get planId from URL
  const [subjects, setSubjects] = useState([]);
  const [name, setName] = useState("");
  const [totalHours, setTotalHours] = useState("");

  useEffect(() => {
    fetchSubjects();
  }, [planId]);

  const fetchSubjects = async () => {
    try {
      const res = await getSubjectsByPlanId(planId);
      setSubjects(res.data || []);
    } catch (err) {
      console.error("Error fetching subjects", err);
    }
  };

  const handleAddSubject = async () => {
    try {
      await addSubject(planId, name, totalHours);
      setName("");
      setTotalHours("");
      fetchSubjects(); // refresh list
    } catch (err) {
      console.error("Error adding subject", err);
    }
  };

  return (
    <div>
      <h2>Subjects for Plan {planId}</h2>

      <input
        type="text"
        placeholder="Subject name"
        value={name}
        onChange={(e) => setName(e.target.value)}
      />

      <input
        type="number"
        placeholder="Total hours"
        value={totalHours}
        onChange={(e) => setTotalHours(e.target.value)}
      />

      <button onClick={handleAddSubject}>Add Subject</button>

      <hr />

      {subjects.length === 0 ? (
        <p>No subjects yet</p>
      ) : (
        subjects.map((sub) => (
          <div key={sub.subjectId}>
            <p>{sub.name} - {sub.totalHours} hours</p>
          </div>
        ))
      )}
    </div>
  );
};

export default Subjects;
