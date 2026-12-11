import java.sql.*;
import java.util.*;
import java.util.function.*;

class Employee {
    String name;
    double salary;

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return name + " ($" + salary + ")";
    }
}

public class Lab_50_51_LambdaAndFunctionalInterfaces {
    public static void main(String[] args) throws SQLException {
        DBUtil.initSchema();
        // 1. Supplier: Generates default employee data
        Supplier<Employee> defaultEmp = () -> new Employee("Trainee", 25000);

        // Save the default employee to the database (ignored if already present)
        Employee trainee = defaultEmp.get();
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement("INSERT IGNORE INTO Employee (name, salary) VALUES (?, ?)")) {
            ps.setString(1, trainee.name);
            ps.setDouble(2, trainee.salary);
            ps.executeUpdate();
        }

        // Load all employees from the database
        List<Employee> list = new ArrayList<>();
        try (Connection con = DBUtil.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT name, salary FROM Employee")) {
            while (rs.next()) list.add(new Employee(rs.getString("name"), rs.getDouble("salary")));
        }

        // 2. Sort using Anonymous Comparator
        list.sort(new Comparator<Employee>() {
            public int compare(Employee e1, Employee e2) {
                return Double.compare(e1.salary, e2.salary);
            }
        });

        // 3. Sort using Lambda Expression (Descending)
        list.sort((e1, e2) -> Double.compare(e2.salary, e1.salary));

        // 4. Predicate: Test condition (salary > 50000)
        Predicate<Employee> highEarner = e -> e.salary > 50000;

        // 5. Function: Transform Employee to uppercase name
        Function<Employee, String> getUpperName = e -> e.name.toUpperCase();

        // 6. Consumer: Display output (using Method Reference)
        Consumer<String> printer = System.out::println;

        System.out.println("--- High Earners ---");
        for (Employee e : list) {
            if (highEarner.test(e)) {
                printer.accept(getUpperName.apply(e));
            }
        }
    }
}
