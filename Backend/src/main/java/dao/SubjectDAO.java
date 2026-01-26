package dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.Subject;

public class SubjectDAO {

    public boolean addSubject(Subject subject) {
        String sql = "INSERT INTO subjects(plan_id, name, total_hours) VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, subject.getPlanId());
            ps.setString(2, subject.getName());
            ps.setInt(3, subject.getTotalHours());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
public List<Subject> getSubjectsByPlanId(int planId) {
    List<Subject> subjects = new ArrayList<>();

    String sql = "SELECT * FROM subjects WHERE plan_id = ?";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setInt(1, planId);
        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            subjects.add(new Subject(
                rs.getInt("subject_id"),
                rs.getInt("plan_id"),
                rs.getString("name"),
                rs.getInt("total_hours")
            ));
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return subjects;
}
public List<Subject> getSubjectsWithProgress(int planId) {
    List<Subject> subjects = new ArrayList<>();

    String sql = """
        SELECT s.subject_id, s.plan_id, s.name, s.total_hours,
               COUNT(st.subtopic_id) as totalTasks,
               SUM(CASE WHEN st.completed = 1 THEN 1 ELSE 0 END) as completedTasks
        FROM subjects s
        LEFT JOIN subtopics st ON s.subject_id = st.subject_id
        WHERE s.plan_id = ?
        GROUP BY s.subject_id
    """;

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setInt(1, planId);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Subject subject = new Subject(
                rs.getInt("subject_id"),
                rs.getInt("plan_id"),
                rs.getString("name"),
                rs.getInt("total_hours")
            );

            subject.setTotalTasks(rs.getInt("totalTasks"));
            subject.setCompletedTasks(rs.getInt("completedTasks"));

            subjects.add(subject);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return subjects;
}
public boolean updateSubtopicStatus(int subtopicId, boolean completed) {
    String sql = "UPDATE subtopics SET completed = ? WHERE subtopic_id = ?";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setBoolean(1, completed);
        ps.setInt(2, subtopicId);

        return ps.executeUpdate() > 0;
    } catch (Exception e) {
        e.printStackTrace();
        return false;
    }
}


}
