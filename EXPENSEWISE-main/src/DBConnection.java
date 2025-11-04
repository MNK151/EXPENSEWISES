import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/expensewise";
    private static final String USER = "root";
    private static final String PASSWORD = "Mnk@0615"; // <-- use your password here

    public static Connection getConnection() {
        try {
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("✅ Connected successfully to MySQL!");
            return conn;
        } catch (SQLException e) {
            System.out.println("❌ Connection failed: " + e.getMessage());
            return null;
        }
    }

    // Add a main() just for testing
    public static void main(String[] args) {
        getConnection();
    }
}
