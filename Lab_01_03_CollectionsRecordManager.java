import java.sql.*;
import java.util.*;

// Simple Student class
class Student {
    int rollNo;
    String name;
    double marks;

    Student(int rollNo, String name, double marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return "RollNo: " + rollNo + ", Name: " + name + ", Marks: " + marks;
    }
}

// JDBC data-access methods for the Student table
class StudentDao {
    static final String COURSE = "General";

    static List<Student> loadAll() throws SQLException {
        List<Student> list = new ArrayList<>();
        try (Connection con = DBUtil.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT id, name, marks FROM Student WHERE course = '" + COURSE + "'")) {
            while (rs.next()) list.add(new Student(rs.getInt("id"), rs.getString("name"), rs.getDouble("marks")));
        }
        return list;
    }

    static void insert(Student s) throws SQLException {
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement("INSERT INTO Student (id, name, course, marks) VALUES (?, ?, ?, ?)")) {
            ps.setInt(1, s.rollNo);
            ps.setString(2, s.name);
            ps.setString(3, COURSE);
            ps.setDouble(4, s.marks);
            ps.executeUpdate();
        }
    }

    static void updateMarks(int id, double marks) throws SQLException {
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement("UPDATE Student SET marks = ? WHERE id = ?")) {
            ps.setDouble(1, marks);
            ps.setInt(2, id);
            ps.executeUpdate();
        }
    }

    static void delete(int id) throws SQLException {
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement("DELETE FROM Student WHERE id = ?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}

public class Lab_01_03_CollectionsRecordManager {
    public static void main(String[] args) throws SQLException {
        DBUtil.initSchema();

        // ArrayList to store all student records
        ArrayList<Student> studentList = new ArrayList<>();
        // HashSet to ensure unique student IDs
        HashSet<Integer> uniqueIds = new HashSet<>();
        // HashMap for fast ID-based searching
        HashMap<Integer, Student> studentMap = new HashMap<>();

        // 0. LOAD existing records from the database into the collections
        for (Student s : StudentDao.loadAll()) {
            studentList.add(s);
            uniqueIds.add(s.rollNo);
            studentMap.put(s.rollNo, s);
        }
        System.out.println("Loaded " + studentList.size() + " record(s) from database.\n");

        // 1. ADD students (saved to the database too)
        addStudent(new Student(101, "Aman", 85.5), studentList, uniqueIds, studentMap);
        addStudent(new Student(102, "Riya", 92.0), studentList, uniqueIds, studentMap);
        addStudent(new Student(103, "Kabir", 78.0), studentList, uniqueIds, studentMap);
        addStudent(new Student(101, "Duplicate", 60.0), studentList, uniqueIds, studentMap); // Rejected

        // 2. DISPLAY all students
        System.out.println("--- All Students ---");
        for (Student s : studentList) {
            System.out.println(s);
        }

        // 3. SEARCH by ID using HashMap
        System.out.println("\n--- Search RollNo 102 ---");
        System.out.println(studentMap.get(102));

        // 4. UPDATE marks (in memory and in the database)
        if (studentMap.containsKey(103)) {
            studentMap.get(103).marks = 88.0;
            StudentDao.updateMarks(103, 88.0);
            System.out.println("\nUpdated RollNo 103 marks to 88.0");
        }

        // 5. SORT by marks using Comparator (Descending order)
        studentList.sort(new Comparator<Student>() {
            @Override
            public int compare(Student s1, Student s2) {
                return Double.compare(s2.marks, s1.marks);
            }
        });
        System.out.println("\n--- Sorted by Marks (Highest First) ---");
        for (Student s : studentList) {
            System.out.println(s);
        }

        // 6. DELETE student (from collections and database)
        Student removed = studentMap.remove(101);
        if (removed != null) {
            studentList.remove(removed);
            uniqueIds.remove(101);
            StudentDao.delete(101);
            System.out.println("\nDeleted RollNo 101");
        }
    }

    static void addStudent(Student s, ArrayList<Student> list, HashSet<Integer> ids, HashMap<Integer, Student> map) {
        if (ids.add(s.rollNo)) { // returns false if ID already exists
            try {
                StudentDao.insert(s); // persist first
                list.add(s);
                map.put(s.rollNo, s);
            } catch (SQLException e) {
                ids.remove(s.rollNo);
                System.out.println("DB insert failed for " + s.rollNo + ": " + e.getMessage());
            }
        } else {
            System.out.println("Duplicate ID ignored: " + s.rollNo);
        }
    }
}
