package dao;
import config.DBConnection;
import model.Subject;
import java.sql.*;

public class SubjectDAO {

    public boolean addSubject(Subject subject) {
        String sql = "INSERT INTO subjects (plan_id, name, total_hours) VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, subject.getPlanId());
            stmt.setString(2, subject.getName());
            stmt.setInt(3, subject.getTotalHours());

            stmt.executeUpdate();
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
