import java.sql.*;

/**
 * Shared JDBC helper used by every lab that talks to the database.
 * Change the defaults below, or override them at run time, e.g.
 *   java -Ddb.url=jdbc:mysql://localhost:3306/college_db -Ddb.user=root -Ddb.pass=root Lab_xx
 */
public class DBUtil {
    static final String URL  = System.getProperty("db.url",
            "jdbc:mysql://localhost:3306/college_db?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true");
    static final String USER = System.getProperty("db.user", "root");
    static final String PASS = System.getProperty("db.pass", "root");

    /** Opens a new connection. Always use inside try-with-resources. */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    /** Creates the tables used by the labs (if missing) and inserts sample rows (if empty). */
    public static void initSchema() {
        try (Connection con = getConnection(); Statement st = con.createStatement()) {
            st.executeUpdate("CREATE TABLE IF NOT EXISTS Student (id INT PRIMARY KEY, name VARCHAR(50), "
                    + "course VARCHAR(50), marks DOUBLE)");
            st.executeUpdate("CREATE TABLE IF NOT EXISTS Accounts (acc_id INT PRIMARY KEY, balance DOUBLE)");
            st.executeUpdate("CREATE TABLE IF NOT EXISTS Employee (name VARCHAR(50) PRIMARY KEY, salary DOUBLE)");

            st.executeUpdate("INSERT IGNORE INTO Accounts VALUES (1, 5000), (2, 3000)");
            st.executeUpdate("INSERT IGNORE INTO Employee VALUES ('Rahul', 55000), ('Priya', 75000)");
        } catch (SQLException e) {
            System.out.println("Database setup failed: " + e.getMessage());
        }
    }
}
