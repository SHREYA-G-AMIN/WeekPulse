package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.Subtopic;

public class SubtopicDAO {

    public boolean addSubtopic(Subtopic s) {
        String sql = "INSERT INTO subtopics (subject_id, name, estimated_hours, completed) VALUES (?,?,?,?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, s.getSubjectId());
            ps.setString(2, s.getName());
            ps.setInt(3, s.getEstimatedHours());
            ps.setBoolean(4, s.isCompleted());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Subtopic> getSubtopicsBySubjectId(int subjectId) {
        List<Subtopic> list = new ArrayList<>();
        String sql = "SELECT * FROM subtopics WHERE subject_id=?";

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

  
    public int getCompletedHoursBySubject(int subjectId) {
    String sql = "SELECT SUM(estimated_hours) as total FROM subtopics WHERE subject_id=? AND completed=1";
    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setInt(1, subjectId);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            return rs.getInt("total");
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return 0;
}
public boolean deleteSubtopic(int subtopicId) {
    String sql = "DELETE FROM subtopics WHERE subtopic_id = ?";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setInt(1, subtopicId);
        return ps.executeUpdate() > 0;

    } catch (Exception e) {
        e.printStackTrace();
    }
    return false;
}


public boolean updateSubtopicCompleted(int subtopicId, boolean completed) {

    String sql = "UPDATE subtopics SET completed = ? WHERE subtopic_id = ?";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setBoolean(1, completed);
        ps.setInt(2, subtopicId);

        int rows = ps.executeUpdate();
        System.out.println("Rows updated = " + rows);

        return rows > 0;

    } catch (Exception e) {
        e.printStackTrace();
        return false;
    }
}


}
