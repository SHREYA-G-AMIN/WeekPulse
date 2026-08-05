package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.LinkedHashMap;

import model.Subtopic;

public class SubtopicDAO {

    public boolean addSubtopic(Subtopic s) {
        String sql = "INSERT INTO subtopics (subject_id, name, estimated_hours, completed, due_date) VALUES (?,?,?,?,?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, s.getSubjectId());
            ps.setString(2, s.getName());
            ps.setInt(3, s.getEstimatedHours());
            ps.setBoolean(4, s.isCompleted());
            ps.setString(5, s.getDueDate());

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
                    rs.getBoolean("completed"),
                    rs.getString("due_date")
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
public List<Map<String, Object>> getTodayForUser(int userId, String date) {
    List<Map<String, Object>> list = new ArrayList<>();
    String sql = "SELECT st.subtopic_id, st.subject_id, st.name, st.estimated_hours, st.completed, st.due_date, " +
            "s.name subject_name, p.plan_id FROM subtopics st " +
            "JOIN subjects s ON s.subject_id=st.subject_id JOIN weekly_plans p ON p.plan_id=s.plan_id " +
            "WHERE p.user_id=? AND st.due_date=? ORDER BY st.completed, s.name, st.subtopic_id";
    try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setInt(1, userId); ps.setString(2, date);
        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Map<String, Object> task = new LinkedHashMap<>();
                task.put("subtopicId", rs.getInt("subtopic_id")); task.put("subjectId", rs.getInt("subject_id"));
                task.put("name", rs.getString("name")); task.put("estimatedHours", rs.getInt("estimated_hours"));
                task.put("completed", rs.getBoolean("completed")); task.put("dueDate", rs.getString("due_date"));
                task.put("subjectName", rs.getString("subject_name")); task.put("planId", rs.getInt("plan_id"));
                list.add(task);
            }
        }
    } catch (Exception e) { throw new RuntimeException("Could not load today's tasks", e); }
    return list;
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

        ps.setInt(1, completed?1:0);
        ps.setInt(2, subtopicId);

        int rows = ps.executeUpdate();
        System.out.println("Rows updated = " + rows);

        return rows > 0;

    } catch (Exception e) {
        e.printStackTrace();
        return false;
    }
}
public boolean updateSubtopic(int id,String name,int hours,String dueDate){
    try(Connection conn=DBConnection.getConnection();PreparedStatement ps=conn.prepareStatement("UPDATE subtopics SET name=?,estimated_hours=?,due_date=? WHERE subtopic_id=?")){
        ps.setString(1,name);ps.setInt(2,hours);ps.setString(3,dueDate);ps.setInt(4,id);return ps.executeUpdate()>0;
    }catch(Exception e){throw new RuntimeException("Could not update task",e);}
}


}
