package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class OwnershipDAO {
    private boolean exists(String sql, int resourceId, int userId) {
        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, resourceId); ps.setInt(2, userId);
            try (ResultSet rs = ps.executeQuery()) { return rs.next(); }
        } catch (Exception e) { throw new RuntimeException("Could not verify ownership", e); }
    }
    public boolean plan(int planId, int userId) {
        return exists("SELECT 1 FROM weekly_plans WHERE plan_id=? AND user_id=?", planId, userId);
    }
    public boolean subject(int subjectId, int userId) {
        return exists("SELECT 1 FROM subjects s JOIN weekly_plans p ON p.plan_id=s.plan_id WHERE s.subject_id=? AND p.user_id=?", subjectId, userId);
    }
    public boolean subtopic(int subtopicId, int userId) {
        return exists("SELECT 1 FROM subtopics st JOIN subjects s ON s.subject_id=st.subject_id JOIN weekly_plans p ON p.plan_id=s.plan_id WHERE st.subtopic_id=? AND p.user_id=?", subtopicId, userId);
    }
}
