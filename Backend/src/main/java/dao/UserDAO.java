package dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import model.User;
public class UserDAO {
    //Insert user (Signup)
    public boolean createUser(User user){
        String sql="insert into users(name,email,password_hash) values(?,?,?)";
        try(Connection conn=DBConnection.getConnection();
            PreparedStatement stmt=conn.prepareStatement(sql)){
            stmt.setString(1,user.getName());
            stmt.setString(2,user.getEmail());
            stmt.setString(3,user.getPasswordHash());
            stmt.executeUpdate();
            return true;
        }catch(Exception e){
            e.printStackTrace();
            return false;
        }
    }
    //Fetch user by email (login)
    public User getUserByEmail(String email){
        String sql="select * from users  where email=?";
        try(Connection conn=DBConnection.getConnection();
            PreparedStatement stmt=conn.prepareStatement(sql)){
            stmt.setString(1,email);
            ResultSet rs=stmt.executeQuery();
            if(rs.next()){
                return new User(
                    rs.getInt("user_id"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getString("password_hash")
                );
            }
        }catch(Exception e){
            e.printStackTrace();
        }
        return null;
    }
    public boolean emailExists(String email) {
        return getUserByEmail(email) != null;
    }
    public boolean updatePassword(int userId, String passwordHash) {
        try (Connection conn=DBConnection.getConnection(); PreparedStatement stmt=conn.prepareStatement("UPDATE users SET password_hash=? WHERE user_id=?")) {
            stmt.setString(1,passwordHash); stmt.setInt(2,userId); return stmt.executeUpdate()>0;
        } catch (Exception e) { throw new RuntimeException("Could not update password",e); }
    }
}
