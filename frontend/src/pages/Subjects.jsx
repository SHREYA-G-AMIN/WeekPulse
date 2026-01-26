import React, { useEffect, useState } from "react";
import { useParams } from "react-router-dom";
import { getSubjectsByPlanId, addSubject } from "../api/api";
import { Link} from "react-router-dom";

const Subjects = () => {
  const { planId } = useParams();
  const [subjects, setSubjects] = useState([]);
  const [name, setName] = useState("");
  const [totalHours, setTotalHours] = useState("");

  const fetchSubjects = async () => {
    const res = await getSubjectsByPlanId(planId);
    setSubjects(res.data);
  };

  useEffect(() => {
    fetchSubjects();
  }, [planId]);

  const handleSubmit = async (e) => {
    e.preventDefault();

    const subjectData = {
      planId: parseInt(planId),
      name,
      totalHours: parseInt(totalHours)
    };

    await addSubject(subjectData);
    setName("");
    setTotalHours("");
    fetchSubjects();
  };

  return (
    <div>
      <h2>Subjects for Plan {planId}</h2>

      <form onSubmit={handleSubmit}>
        <input
          placeholder="Subject name"
          value={name}
          onChange={(e) => setName(e.target.value)}
        />

        <input
          placeholder="Total hours"
          value={totalHours}
          onChange={(e) => setTotalHours(e.target.value)}
        />

        <button>Add Subject</button>
      </form>

      <hr />
{subjects.map((s) => (
        <div key={s.subjectId} style={{ border: "1px solid gray", margin: "10px", padding: "10px" }}>
          <p><b>{s.name}</b></p>
          <p>Total Hours: {s.totalHours}</p>
          <button><Link to={`/tasks/${s.subjectId}`}>
      {`View Tasks for ${s.name}`}
    </Link></button>
        </div>
      ))}
     
    </div>
  );
};

export default Subjects;

