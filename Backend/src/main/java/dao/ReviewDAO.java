package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.LinkedHashMap;
import java.util.Map;

public class ReviewDAO {
    public Map<String, Object> get(int planId) {
        Map<String, Object> review = new LinkedHashMap<>();
        String totals = "SELECT p.total_hours planned_hours, COUNT(st.subtopic_id) total_tasks, " +
                "COALESCE(SUM(CASE WHEN st.completed=1 THEN 1 ELSE 0 END),0) completed_tasks, " +
                "COALESCE(SUM(CASE WHEN st.completed=1 THEN st.estimated_hours ELSE 0 END),0) completed_hours " +
                "FROM weekly_plans p LEFT JOIN subjects s ON s.plan_id=p.plan_id LEFT JOIN subtopics st ON st.subject_id=s.subject_id " +
                "WHERE p.plan_id=? GROUP BY p.plan_id";
        try (Connection conn=DBConnection.getConnection(); PreparedStatement ps=conn.prepareStatement(totals)) {
            ps.setInt(1,planId); try(ResultSet rs=ps.executeQuery()){if(rs.next()){
                review.put("plannedHours",rs.getInt("planned_hours")); review.put("totalTasks",rs.getInt("total_tasks"));
                review.put("completedTasks",rs.getInt("completed_tasks")); review.put("completedHours",rs.getInt("completed_hours"));
            }}
            try(PreparedStatement best=conn.prepareStatement("SELECT s.name, COALESCE(SUM(CASE WHEN st.completed=1 THEN st.estimated_hours ELSE 0 END),0) score FROM subjects s LEFT JOIN subtopics st ON st.subject_id=s.subject_id WHERE s.plan_id=? GROUP BY s.subject_id ORDER BY score DESC LIMIT 1")){
                best.setInt(1,planId); try(ResultSet rs=best.executeQuery()){review.put("bestSubject",rs.next()?rs.getString("name"):null);}
            }
            try(PreparedStatement saved=conn.prepareStatement("SELECT reflection FROM weekly_review WHERE plan_id=? ORDER BY review_id DESC LIMIT 1")){
                saved.setInt(1,planId); try(ResultSet rs=saved.executeQuery()){review.put("reflection",rs.next()?rs.getString("reflection"):"");}
            }
        } catch(Exception e){throw new RuntimeException("Could not load weekly review",e);}
        int total=(int)review.getOrDefault("totalTasks",0), completed=(int)review.getOrDefault("completedTasks",0);
        review.put("pendingTasks",total-completed); review.put("completionPercentage",total==0?0:Math.round(completed*100f/total));
        return review;
    }
    public void saveReflection(int planId,String reflection){
        try(Connection conn=DBConnection.getConnection();PreparedStatement ps=conn.prepareStatement("INSERT INTO weekly_review(plan_id,reflection) VALUES(?,?)")){
            ps.setInt(1,planId);ps.setString(2,reflection);ps.executeUpdate();
        }catch(Exception e){throw new RuntimeException("Could not save reflection",e);}
    }
}
