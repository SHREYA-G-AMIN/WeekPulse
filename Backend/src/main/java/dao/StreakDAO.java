package dao;
import config.DBConnection;
import model.Streak;
import java.sql.*;

public class StreakDAO {

    public void createIfNotExists(int userId) throws SQLException {
        Connection conn = DBConnection.getConnection();
        String sql = "INSERT OR IGNORE INTO streaks (user_id) VALUES (?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, userId);
        ps.executeUpdate();
        ps.close();
    }

    public Streak getByUserId(int userId) throws SQLException {
        Connection conn = DBConnection.getConnection();
        String sql = "SELECT * FROM streaks WHERE user_id = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, userId);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            Streak streak = new Streak(userId);
            streak.setCurrentStreak(rs.getInt("current_streak"));
            streak.setLongestStreak(rs.getInt("longest_streak"));
            streak.setLastCompletedDate(rs.getString("last_completed"));
            return streak;
        }
        return null;
    }

    public void update(Streak streak) throws SQLException {
        Connection conn = DBConnection.getConnection();
        String sql = "UPDATE streaks SET current_streak=?, longest_streak=?, last_completed=? WHERE user_id=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, streak.getCurrentStreak());
        ps.setInt(2, streak.getLongestStreak());
        ps.setString(3, streak.getLastCompletedDate());
        ps.setInt(4, streak.getUserId());
        ps.executeUpdate();
        ps.close();
    }
}

