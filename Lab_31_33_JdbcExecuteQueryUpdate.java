import java.sql.*;
import java.util.Scanner;

public class Lab_31_33_JdbcExecuteQueryUpdate {

    public static void main(String[] args) {
        DBUtil.initSchema(); // creates tables / sample data if missing
        try (Connection con = DBUtil.getConnection();
             Statement stmt = con.createStatement();
             Scanner sc = new Scanner(System.in)) {

            System.out.print("Enter ID, Name, Course, Marks: ");
            int id = sc.nextInt();
            String name = sc.next();
            String course = sc.next();
            double marks = sc.nextDouble();

            // 1. INSERT using executeUpdate()
            int rowsInserted = stmt.executeUpdate("INSERT INTO Student VALUES (" + id + ", '" + name + "', '" + course + "', " + marks + ")");
            System.out.println("Rows inserted: " + rowsInserted);

            // 2. UPDATE using executeUpdate()
            int rowsUpdated = stmt.executeUpdate("UPDATE Student SET marks = 95.0 WHERE id = " + id);
            System.out.println("Rows updated: " + rowsUpdated);

            // 3. SELECT using executeQuery()
            ResultSet rs = stmt.executeQuery("SELECT * FROM Student");
            while (rs.next()) {
                System.out.println(rs.getInt(1) + " - " + rs.getString(2) + " - " + rs.getDouble(4));
            }

            // 4. DELETE using executeUpdate()
            int rowsDeleted = stmt.executeUpdate("DELETE FROM Student WHERE id = " + id);
            System.out.println("Rows deleted: " + rowsDeleted);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
