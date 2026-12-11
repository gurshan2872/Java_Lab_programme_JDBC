import java.sql.*;
import java.util.*;
import java.util.stream.*;

class StudentRecord {
    String name;
    String dept;
    double marks;

    StudentRecord(String name, String dept, double marks) {
        this.name = name;
        this.dept = dept;
        this.marks = marks;
    }

    public String getName() { return name; }
    public String getDept() { return dept; }
    public double getMarks() { return marks; }

    @Override
    public String toString() { return name + "(" + marks + ")"; }
}

public class Lab_56_57_CollectorsAnalytics {
    public static void main(String[] args) throws SQLException {
        DBUtil.initSchema();
        // Sample data: ids 301-304 are inserted only if they are not already in the table
        try (Connection con = DBUtil.getConnection();
             Statement st = con.createStatement()) {
            st.executeUpdate("INSERT IGNORE INTO Student VALUES "
                    + "(301, 'Aarav', 'CSE', 85), (302, 'Diya', 'ECE', 92), "
                    + "(303, 'Rohan', 'CSE', 35), (304, 'Meera', 'ECE', 78)");
        }

        // Load students from the database (course column is used as the department)
        List<StudentRecord> students = new ArrayList<>();
        try (Connection con = DBUtil.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT name, course, marks FROM Student")) {
            while (rs.next()) {
                students.add(new StudentRecord(rs.getString("name"), rs.getString("course"), rs.getDouble("marks")));
            }
        }

        // 1. toList() and toSet()
        List<String> namesList = students.stream().map(StudentRecord::getName).collect(Collectors.toList());
        Set<String> deptsSet = students.stream().map(StudentRecord::getDept).collect(Collectors.toSet());

        // 2. joining()
        String joinedNames = students.stream().map(StudentRecord::getName).collect(Collectors.joining(", "));
        System.out.println("All Students: " + joinedNames);
        System.out.println("Departments: " + deptsSet);

        // 3. groupingBy() Department
        Map<String, List<StudentRecord>> byDept = students.stream()
                .collect(Collectors.groupingBy(StudentRecord::getDept));
        System.out.println("Grouped by Dept: " + byDept);

        // 4. partitioningBy() Pass (>= 40) vs Fail (< 40)
        Map<Boolean, List<StudentRecord>> passFail = students.stream()
                .collect(Collectors.partitioningBy(s -> s.getMarks() >= 40));
        System.out.println("Pass/Fail Partition: " + passFail);

        // 5. counting() and summarizingDouble()
        long total = students.stream().collect(Collectors.counting());
        DoubleSummaryStatistics stats = students.stream()
                .collect(Collectors.summarizingDouble(StudentRecord::getMarks));

        System.out.println("Total: " + total + " | Avg: " + stats.getAverage() +
                           " | Min: " + stats.getMin() + " | Max: " + stats.getMax());
    }
}
