import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static final String URL =
    "jdbc:mysql://localhost:3307/weekpulse_db?useSSL=false&serverTimezone=UTC";

    private static final String USER = "weekpulse_user";
    private static final String PASSWORD = "weekpulse123";

    public static Connection getConnection() {
        try {
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            return conn;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}

