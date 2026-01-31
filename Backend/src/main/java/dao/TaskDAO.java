package dao;
import java.sql.Connection;
import java.sql.PreparedStatement;

import model.Task;

public class TaskDAO {

    public void addTask(Task task) {
        String sql = "INSERT INTO tasks (subtopic_id, user_id, date_assigned, hours, status) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, task.getSubtopicId());
            stmt.setInt(2, task.getUserId());
            stmt.setString(3, task.getDateAssigned().toString());
            stmt.setInt(4, task.getHours());
            stmt.setString(5, task.getStatus());

            stmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateStatus(int taskId, String string) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'updateStatus'");
    }
    public boolean markTaskCompleted(int taskId) {

    String sql =
    "UPDATE tasks " +
    "SET status = 'COMPLETED', " +
    "completed_at = CURRENT_TIMESTAMP " +
    "WHERE task_id = ? AND status = 'PENDING'";


    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setInt(1, taskId);
        return ps.executeUpdate() > 0;

    } catch (Exception e) {
        e.printStackTrace();
        return false;
    }
}
public boolean updateTaskStatus(int taskId, boolean completed) {

    String sql = "UPDATE tasks SET status = ? WHERE task_id = ?";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setString(1, completed ? "COMPLETED" : "PENDING");
        ps.setInt(2, taskId);

        int rows = ps.executeUpdate();
        return rows > 0;

    } catch (Exception e) {
        e.printStackTrace(); // VERY IMPORTANT
        return false;
    }
}


}