import java.sql.*;

public class Main {
    public static void main(String[] args) {
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            Class.forName("org.postgresql.Driver");

            String url = "jdbc:postgresql://localhost:5433/internship_day1";
            String user = "postgres";
            String password = "12345678";

            conn = DriverManager.getConnection(url, user, password);
            System.out.println("Connected successfully!");

            stmt = conn.createStatement();

            // Get all tables
            String sql = "SELECT table_name FROM information_schema.tables WHERE table_schema = 'public'";
            rs = stmt.executeQuery(sql);

            System.out.println("Tables in database:");
            while (rs.next()) {
                System.out.println("- " + rs.getString("table_name"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if (rs != null) rs.close(); } catch (Exception ignored) {}
            try { if (stmt != null) stmt.close(); } catch (Exception ignored) {}
            try { if (conn != null) conn.close(); } catch (Exception ignored) {}

            System.out.println("All connections closed.");
        }
    }
}
