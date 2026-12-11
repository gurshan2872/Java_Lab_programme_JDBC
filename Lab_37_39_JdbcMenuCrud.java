import java.sql.*;
import java.util.Scanner;

public class Lab_37_39_JdbcMenuCrud {

    public static void main(String[] args) {
        DBUtil.initSchema(); // creates tables / sample data if missing
        try (Connection con = DBUtil.getConnection();
             Scanner sc = new Scanner(System.in)) {

            while (true) {
                System.out.println("\n1-Add  2-Display All  3-Search by ID  4-Update  5-Delete  6-Exit");
                System.out.print("Choose option: ");
                int choice = sc.nextInt();

                if (choice == 6) break;

                switch (choice) {
                    case 1: // Add
                        PreparedStatement addPs = con.prepareStatement("INSERT INTO Student VALUES (?, ?, ?, ?)");
                        System.out.print("Enter ID, Name, Course, Marks: ");
                        addPs.setInt(1, sc.nextInt());
                        addPs.setString(2, sc.next());
                        addPs.setString(3, sc.next());
                        addPs.setDouble(4, sc.nextDouble());
                        addPs.executeUpdate();
                        System.out.println("Student Added!");
                        break;

                    case 2: // Display All
                        ResultSet rs = con.createStatement().executeQuery("SELECT * FROM Student");
                        while (rs.next()) {
                            System.out.println(rs.getInt(1) + " | " + rs.getString(2) + " | " + rs.getString(3) + " | " + rs.getDouble(4));
                        }
                        break;

                    case 3: // Search by ID
                        PreparedStatement searchPs = con.prepareStatement("SELECT * FROM Student WHERE id = ?");
                        System.out.print("Enter ID: ");
                        searchPs.setInt(1, sc.nextInt());
                        ResultSet srs = searchPs.executeQuery();
                        if (srs.next()) System.out.println("Name: " + srs.getString("name") + ", Marks: " + srs.getDouble("marks"));
                        else System.out.println("Not found!");
                        break;

                    case 4: // Update
                        PreparedStatement updPs = con.prepareStatement("UPDATE Student SET marks = ? WHERE id = ?");
                        System.out.print("Enter ID and New Marks: ");
                        int uid = sc.nextInt();
                        updPs.setDouble(1, sc.nextDouble());
                        updPs.setInt(2, uid);
                        updPs.executeUpdate();
                        System.out.println("Updated!");
                        break;

                    case 5: // Delete
                        PreparedStatement delPs = con.prepareStatement("DELETE FROM Student WHERE id = ?");
                        System.out.print("Enter ID to delete: ");
                        delPs.setInt(1, sc.nextInt());
                        delPs.executeUpdate();
                        System.out.println("Deleted!");
                        break;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
