import java.io.*;
import java.sql.*;
import java.util.*;

// Simple Generic Box<T> class
class Box<T> {
    private T item;
    public void store(T item) { this.item = item; }
    public T get() { return item; }
}

class FileStudent {
    int id;
    String name;
    double marks;

    FileStudent(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public String toCSV() {
        return id + "," + name + "," + marks;
    }
}

public class Lab_58_60_GenericsAndFileHandling {
    public static void main(String[] args) {
        // Part 1: Generic Box demonstration
        Box<String> strBox = new Box<>();
        strBox.store("Java Generics");
        System.out.println("String Box: " + strBox.get());

        Box<Integer> intBox = new Box<>();
        intBox.store(100);
        System.out.println("Integer Box: " + intBox.get());

        // Part 2: File Handling + Collections Integration
        String inputFile = "students_input.csv";
        String outputFile = "students_updated.csv";
        ArrayList<FileStudent> list = new ArrayList<>();

        // Create sample input file first so program runs out-of-the-box
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(inputFile))) {
            bw.write("501,Aman,80.0\n");
            bw.write("502,Riya,90.0\n");
        } catch (IOException e) { e.printStackTrace(); }

        // Read, validate, parse, and store into ArrayList
        try (BufferedReader br = new BufferedReader(new FileReader(inputFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    int id = Integer.parseInt(parts[0].trim());
                    String name = parts[1].trim();
                    double marks = Double.parseDouble(parts[2].trim());
                    list.add(new FileStudent(id, name, marks));
                }
            }
        } catch (IOException e) { e.printStackTrace(); }

        // Store the file records in the database (re-running resets marks to the file values)
        DBUtil.initSchema();
        try (Connection con = DBUtil.getConnection()) {
            String upsert = "INSERT INTO Student (id, name, course, marks) VALUES (?, ?, 'FILE', ?) "
                          + "ON DUPLICATE KEY UPDATE name = VALUES(name), marks = VALUES(marks)";
            try (PreparedStatement ps = con.prepareStatement(upsert)) {
                for (FileStudent s : list) {
                    ps.setInt(1, s.id);
                    ps.setString(2, s.name);
                    ps.setDouble(3, s.marks);
                    ps.executeUpdate();
                }
            }

            // Perform the update in the database (+5 bonus marks to ID 501)
            try (PreparedStatement ps = con.prepareStatement("UPDATE Student SET marks = marks + 5 WHERE id = ?")) {
                ps.setInt(1, 501);
                ps.executeUpdate();
            }

            // Read the updated records back from the database
            list.clear();
            try (Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery("SELECT id, name, marks FROM Student WHERE course = 'FILE' ORDER BY id")) {
                while (rs.next()) list.add(new FileStudent(rs.getInt("id"), rs.getString("name"), rs.getDouble("marks")));
            }
            System.out.println("Records stored and updated in database.");
        } catch (SQLException e) { e.printStackTrace(); }

        // Write updated records (from the database) to new file
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(outputFile))) {
            for (FileStudent s : list) {
                bw.write(s.toCSV());
                bw.newLine();
            }
            System.out.println("Updated records written to " + outputFile);
        } catch (IOException e) { e.printStackTrace(); }
    }
}
