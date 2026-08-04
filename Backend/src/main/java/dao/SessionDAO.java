package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDateTime;
import java.util.UUID;

public class SessionDAO {
    public String create(int userId) {
        String token = UUID.randomUUID() + "." + UUID.randomUUID();
        String sql = "INSERT INTO sessions(token, user_id, expires_at) VALUES(?,?,?)";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, token);
            ps.setInt(2, userId);
            ps.setString(3, LocalDateTime.now().plusDays(30).toString());
            ps.executeUpdate();
            return token;
        } catch (Exception e) { throw new RuntimeException("Could not create session", e); }
    }

    public Integer findUserId(String token) {
        String sql = "SELECT user_id FROM sessions WHERE token=? AND expires_at > ?";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, token);
            ps.setString(2, LocalDateTime.now().toString());
            try (ResultSet rs = ps.executeQuery()) { return rs.next() ? rs.getInt("user_id") : null; }
        } catch (Exception e) { throw new RuntimeException("Could not validate session", e); }
    }

    public void delete(String token) {
        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement("DELETE FROM sessions WHERE token=?")) {
            ps.setString(1, token); ps.executeUpdate();
        } catch (Exception e) { throw new RuntimeException("Could not end session", e); }
    }
    public void deleteForUser(int userId) {
        try (Connection conn=DBConnection.getConnection(); PreparedStatement ps=conn.prepareStatement("DELETE FROM sessions WHERE user_id=?")) {
            ps.setInt(1,userId); ps.executeUpdate();
        } catch (Exception e) { throw new RuntimeException("Could not end user sessions",e); }
    }
}
