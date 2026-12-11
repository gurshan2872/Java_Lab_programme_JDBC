import java.sql.*;

public class Lab_34_36_PreparedStatementDemo {

    public static void main(String[] args) {
        DBUtil.initSchema(); // creates tables / sample data if missing
        try (Connection con = DBUtil.getConnection()) {

            // Clean up id 201 from any earlier run so this lab can be re-run
            try (PreparedStatement clean = con.prepareStatement("DELETE FROM Student WHERE id = ?")) {
                clean.setInt(1, 201);
                clean.executeUpdate();
            }

            // 1. INSERT using ? placeholders (Prevents SQL Injection & compiles faster)
            String insertSQL = "INSERT INTO Student (id, name, course, marks) VALUES (?, ?, ?, ?)";
            try (PreparedStatement ps = con.prepareStatement(insertSQL)) {
                ps.setInt(1, 201);
                ps.setString(2, "Neha");
                ps.setString(3, "MCA");
                ps.setDouble(4, 91.0);
                ps.executeUpdate();
                System.out.println("Inserted using PreparedStatement.");
            }

            // 2. SEARCH using ? placeholder
            String searchSQL = "SELECT * FROM Student WHERE id = ?";
            try (PreparedStatement ps = con.prepareStatement(searchSQL)) {
                ps.setInt(1, 201);
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    System.out.println("Found: " + rs.getString("name") + " (" + rs.getDouble("marks") + ")");
                }
            }

            // 3. UPDATE using ? placeholder
            String updateSQL = "UPDATE Student SET marks = ? WHERE id = ?";
            try (PreparedStatement ps = con.prepareStatement(updateSQL)) {
                ps.setDouble(1, 96.5);
                ps.setInt(2, 201);
                ps.executeUpdate();
                System.out.println("Updated marks using PreparedStatement.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
