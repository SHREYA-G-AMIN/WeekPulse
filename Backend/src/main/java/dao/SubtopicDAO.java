package dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.Subtopic;

public class SubtopicDAO {

    public boolean addSubtopic(int subjectId, Subtopic subtopic) {
    String sql = "INSERT INTO subtopics(subject_id, name, estimated_hours, completed) VALUES (?, ?, ?, ?)";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setInt(1, subjectId);
        ps.setString(2, subtopic.getName());
        ps.setInt(3, subtopic.getEstimatedHours());   // NEW
        ps.setBoolean(4, subtopic.isCompleted());

        return ps.executeUpdate() > 0;

    } catch (Exception e) {
        e.printStackTrace();
        return false;
    }
}

public boolean updateSubtopicStatus(int id, boolean completed) {
        String sql = "UPDATE subtopics SET completed=? WHERE subtopic_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setBoolean(1, completed);
            ps.setInt(2, id);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    public List<Subtopic> getSubtopicsBySubjectId(int subjectId) {
        List<Subtopic> list = new ArrayList<>();
        String sql = "SELECT * FROM subtopics WHERE subject_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, subjectId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new Subtopic(
                    rs.getInt("subtopic_id"),
                    rs.getInt("subject_id"),
                    rs.getString("name"),
                     rs.getInt("estimated_hours"),
                    rs.getBoolean("completed")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    
    
}
