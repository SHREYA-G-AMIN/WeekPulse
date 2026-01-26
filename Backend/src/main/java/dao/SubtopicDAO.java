package dao;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Subtopic;
import model.Subject;

public class SubtopicDAO {

    public boolean addSubtopic(int subjectId, Subtopic subtopic) {
        String sql = "INSERT INTO subtopics(subject_id, name, completed) VALUES (?, ?, false)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, subjectId);
            ps.setString(2, subtopic.getName());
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
                    rs.getBoolean("completed")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    
    
}
