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

}
