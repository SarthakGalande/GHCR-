import java.sql.*;
public class DBConnection {
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(System.getenv("DB_URL"),
            System.getenv("DB_USER"), System.getenv("DB_PASSWORD"));
    }
    public static void initialize() throws SQLException {
        try (Connection c = getConnection(); Statement s = c.createStatement()) {
            s.executeUpdate("CREATE TABLE IF NOT EXISTS student (id INT PRIMARY KEY, name VARCHAR(50), age INT, department VARCHAR(50))");
        }
    }
}
