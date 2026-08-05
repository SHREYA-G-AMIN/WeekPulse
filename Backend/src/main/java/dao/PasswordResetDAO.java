package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.Instant;

public class PasswordResetDAO {
    public void create(int userId, String tokenHash, Instant expiresAt) {
        try (Connection conn=DBConnection.getConnection()) {
            try (PreparedStatement old=conn.prepareStatement("UPDATE password_reset_tokens SET used=1 WHERE user_id=? AND used=0")) { old.setInt(1,userId); old.executeUpdate(); }
            try (PreparedStatement insert=conn.prepareStatement("INSERT INTO password_reset_tokens(token_hash,user_id,expires_at) VALUES(?,?,?)")) {
                insert.setString(1,tokenHash); insert.setInt(2,userId); insert.setLong(3,expiresAt.getEpochSecond()); insert.executeUpdate();
            }
        } catch (Exception e) { throw new RuntimeException("Could not create reset token",e); }
    }

    public Integer consume(String tokenHash) {
        try (Connection conn=DBConnection.getConnection()) {
            conn.setAutoCommit(false);
            try (PreparedStatement find=conn.prepareStatement("SELECT user_id FROM password_reset_tokens WHERE token_hash=? AND used=0 AND expires_at>?")) {
                find.setString(1,tokenHash); find.setLong(2,Instant.now().getEpochSecond()); ResultSet rs=find.executeQuery();
                if (!rs.next()) { conn.rollback(); return null; }
                int userId=rs.getInt("user_id");
                try (PreparedStatement use=conn.prepareStatement("UPDATE password_reset_tokens SET used=1 WHERE token_hash=? AND used=0")) {
                    use.setString(1,tokenHash); if(use.executeUpdate()!=1){conn.rollback();return null;}
                }
                conn.commit(); return userId;
            } catch(Exception e){conn.rollback();throw e;}
        } catch (Exception e) { throw new RuntimeException("Could not consume reset token",e); }
    }
}
