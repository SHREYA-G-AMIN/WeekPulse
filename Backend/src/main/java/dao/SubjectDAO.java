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

    String sql = "SELECT s.*, COALESCE(SUM(CASE WHEN st.completed = 1 THEN st.estimated_hours ELSE 0 END), 0) completed_hours " +
            "FROM subjects s LEFT JOIN subtopics st ON st.subject_id = s.subject_id WHERE s.plan_id = ? " +
            "GROUP BY s.subject_id ORDER BY s.subject_id DESC";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setInt(1, planId);
        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            subjects.add(new Subject(
                rs.getInt("subject_id"),
                rs.getInt("plan_id"),
                rs.getString("name"),
                rs.getInt("total_hours"),
                rs.getInt("completed_hours")
            ));
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return subjects;
}
public List<Subject> getSubjectsWithProgress(int planId) {
    List<Subject> list = new ArrayList<>();
    String sql = "SELECT s.*, COALESCE(SUM(CASE WHEN st.completed = 1 THEN st.estimated_hours ELSE 0 END), 0) completed_hours " +
            "FROM subjects s LEFT JOIN subtopics st ON st.subject_id = s.subject_id WHERE s.plan_id=? " +
            "GROUP BY s.subject_id ORDER BY s.subject_id DESC";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setInt(1, planId);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            int subjectId = rs.getInt("subject_id");
            int completedHours = rs.getInt("completed_hours");

            Subject subject = new Subject(
                subjectId,
                rs.getInt("plan_id"),
                rs.getString("name"),
                rs.getInt("total_hours"),
                completedHours
            );

            list.add(subject);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return list;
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
public boolean deleteSubject(int subjectId) {
    String sql = "DELETE FROM subjects WHERE subject_id = ?";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setInt(1, subjectId);
        
        return ps.executeUpdate() > 0;

    } catch (Exception e) {
        e.printStackTrace();
    }
    return false;
}
public boolean updateSubjectHours(int subjectId, int totalHours) {
    String sql = "UPDATE subjects SET total_hours=? WHERE subject_id=?";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setInt(1, totalHours);
        ps.setInt(2, subjectId);
        return ps.executeUpdate() > 0;

    } catch (Exception e) {
        e.printStackTrace();
    }
    return false;
}
public boolean updateSubject(int subjectId,String name,int totalHours){
    try(Connection conn=DBConnection.getConnection();PreparedStatement ps=conn.prepareStatement("UPDATE subjects SET name=?,total_hours=? WHERE subject_id=?")){
        ps.setString(1,name);ps.setInt(2,totalHours);ps.setInt(3,subjectId);return ps.executeUpdate()>0;
    }catch(Exception e){throw new RuntimeException("Could not update subject",e);}
}


}
