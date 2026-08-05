package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import model.WeeklyPlan;

public class WeeklyPlanDAO {

    // Create weekly plan
    public boolean createWeeklyPlan(WeeklyPlan plan) {

        String sql = "INSERT INTO weekly_plans (user_id, week_start, week_end, total_hours) VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, plan.getUserId());
            ps.setString(2, plan.getWeekStart().toString());
            ps.setString(3, plan.getWeekEnd().toString());
            ps.setInt(4, plan.getTotalHours());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // Fetch all plans for a user
    public List<WeeklyPlan> getPlansByUser(int userId) {

        List<WeeklyPlan> plans = new ArrayList<>();
        String sql = "SELECT p.*, COUNT(st.subtopic_id) total_tasks, " +
                "COALESCE(SUM(CASE WHEN st.completed = 1 THEN 1 ELSE 0 END), 0) completed_tasks, " +
                "COALESCE(SUM(CASE WHEN st.completed = 1 THEN st.estimated_hours ELSE 0 END), 0) completed_hours " +
                "FROM weekly_plans p LEFT JOIN subjects s ON s.plan_id = p.plan_id " +
                "LEFT JOIN subtopics st ON st.subject_id = s.subject_id " +
                "WHERE p.user_id = ? GROUP BY p.plan_id ORDER BY p.week_start DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                WeeklyPlan plan = new WeeklyPlan(
                        rs.getInt("plan_id"),
                        rs.getInt("user_id"),
                        LocalDate.parse(rs.getString("week_start")),
                        LocalDate.parse(rs.getString("week_end")),
                        rs.getInt("total_hours")
                    );
                plan.setCompletedHours(rs.getInt("completed_hours"));
                plan.setTotalTasks(rs.getInt("total_tasks"));
                plan.setCompletedTasks(rs.getInt("completed_tasks"));
                plans.add(plan);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return plans;
    }
    public boolean deletePlan(int planId, int userId) {
        String sql = "DELETE FROM weekly_plans WHERE plan_id = ? AND user_id = ?";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, planId);
            ps.setInt(2, userId);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            throw new RuntimeException("Could not delete plan", e);
        }
    }
    public boolean updatePlan(int planId,int userId,LocalDate start,LocalDate end,int hours){
        String sql="UPDATE weekly_plans SET week_start=?,week_end=?,total_hours=? WHERE plan_id=? AND user_id=?";
        try(Connection conn=DBConnection.getConnection();PreparedStatement ps=conn.prepareStatement(sql)){
            ps.setString(1,start.toString());ps.setString(2,end.toString());ps.setInt(3,hours);ps.setInt(4,planId);ps.setInt(5,userId);return ps.executeUpdate()>0;
        }catch(Exception e){throw new RuntimeException("Could not update plan",e);}
    }
}
