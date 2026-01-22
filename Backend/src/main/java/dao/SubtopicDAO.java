package dao;
import config.DBConnection;
import model.Subtopic;
import java.sql.*;

public class SubtopicDAO {

    public boolean addSubtopic(Subtopic subtopic) {
        String sql = "INSERT INTO subtopics (subject_id, name, estimated_hours) VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, subtopic.getSubjectId());
            stmt.setString(2, subtopic.getName());
            stmt.setInt(3, subtopic.getEstimatedHours());

            stmt.executeUpdate();
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
