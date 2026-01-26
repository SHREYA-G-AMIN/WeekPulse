package config;
import java.sql.Connection;

import dao.DBConnection;

public class TestConnection {
    public static void main(String[] args) {
        Connection conn = DBConnection.getConnection();

        if (conn != null) {
            System.out.println("✅ Connection successful!");
        } else {
            System.out.println("Connection failed!");
        }
    }
}
