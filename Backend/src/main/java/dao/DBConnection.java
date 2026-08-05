package dao;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class DBConnection {
    private static final String URL = "jdbc:sqlite:" +
            System.getenv().getOrDefault("DATABASE_PATH", "weekpulse.db");

    public static Connection getConnection() {
        try {
            // Load SQLite JDBC driver
            Class.forName("org.sqlite.JDBC");

            // Connect to DB
            Connection conn = DriverManager.getConnection(URL);

            // Enable foreign keys
            Statement fkStmt = conn.createStatement();
            fkStmt.execute("PRAGMA foreign_keys = ON;");
            fkStmt.close();

            // Create all tables if they don't exist
            Statement stmt = conn.createStatement();

            // USERS
            stmt.executeUpdate(
                "CREATE TABLE IF NOT EXISTS users (" +
                "user_id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "name TEXT NOT NULL," +
                "email TEXT NOT NULL UNIQUE," +
                "password_hash TEXT NOT NULL," +
                "created_at DATETIME DEFAULT CURRENT_TIMESTAMP" +
                ");"
            );
            stmt.executeUpdate(
                "CREATE TABLE IF NOT EXISTS sessions (" +
                "token TEXT PRIMARY KEY," +
                "user_id INTEGER NOT NULL," +
                "expires_at DATETIME NOT NULL," +
                "FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE" +
                ");"
            );
            stmt.executeUpdate(
                "CREATE TABLE IF NOT EXISTS password_reset_tokens (" +
                "token_hash TEXT PRIMARY KEY," +
                "user_id INTEGER NOT NULL," +
                "expires_at INTEGER NOT NULL," +
                "used BOOLEAN DEFAULT 0," +
                "FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE" +
                ");"
            );

            // WEEKLY PLANS
            stmt.executeUpdate(
                "CREATE TABLE IF NOT EXISTS weekly_plans (" +
                "plan_id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "user_id INTEGER NOT NULL," +
                "week_start DATE NOT NULL," +
                "week_end DATE NOT NULL," +
                "total_hours INTEGER NOT NULL," +
                "created_at DATETIME DEFAULT CURRENT_TIMESTAMP," +
                "FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE" +
                ");"
            );

            // SUBJECTS
            stmt.executeUpdate(
                "CREATE TABLE IF NOT EXISTS subjects (" +
                "subject_id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "plan_id INTEGER NOT NULL," +
                "name TEXT NOT NULL," +
                "total_hours INTEGER NOT NULL," +
                "FOREIGN KEY (plan_id) REFERENCES weekly_plans(plan_id) ON DELETE CASCADE" +
                ");"
            );

            // SUBTOPICS
            stmt.executeUpdate(
    "CREATE TABLE IF NOT EXISTS subtopics (" +
    "subtopic_id INTEGER PRIMARY KEY AUTOINCREMENT," +
    "subject_id INTEGER NOT NULL," +
    "name TEXT NOT NULL," +
    "estimated_hours INTEGER NOT NULL," +
    "due_date DATE," +
    "completed BOOLEAN DEFAULT 0," +
    "FOREIGN KEY (subject_id) REFERENCES subjects(subject_id) ON DELETE CASCADE" +
    ");"
);
            try { stmt.executeUpdate("ALTER TABLE subtopics ADD COLUMN due_date DATE"); }
            catch (Exception ignored) { /* Existing databases already have the column. */ }


            // TASKS
            stmt.executeUpdate(
                "CREATE TABLE IF NOT EXISTS tasks (" +
                "task_id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "subtopic_id INTEGER NOT NULL," +
                "user_id INTEGER NOT NULL," +
                "date_assigned DATE NOT NULL," +
                "hours INTEGER NOT NULL," +
                "status TEXT DEFAULT 'PENDING'," +
                "completed_at DATETIME," +
                "FOREIGN KEY (subtopic_id) REFERENCES subtopics(subtopic_id) ON DELETE CASCADE," +
                "FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE" +
                ");"
            );

            // STREAKS
            stmt.executeUpdate(
                "CREATE TABLE IF NOT EXISTS streaks (" +
                "streak_id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "user_id INTEGER NOT NULL," +
                "current_streak INTEGER DEFAULT 0," +
                "longest_streak INTEGER DEFAULT 0," +
                "last_completed DATE," +
                "FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE" +
                ");"
            );
            stmt.executeUpdate("CREATE UNIQUE INDEX IF NOT EXISTS idx_streaks_user ON streaks(user_id);");

            // WEEKLY REVIEW
            stmt.executeUpdate(
                "CREATE TABLE IF NOT EXISTS weekly_review (" +
                "review_id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "plan_id INTEGER NOT NULL," +
                "completed_tasks INTEGER DEFAULT 0," +
                "pending_tasks INTEGER DEFAULT 0," +
                "reflection TEXT," +
                "created_at DATETIME DEFAULT CURRENT_TIMESTAMP," +
                "FOREIGN KEY (plan_id) REFERENCES weekly_plans(plan_id) ON DELETE CASCADE" +
                ");"
            );

            stmt.close();
            return conn;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
