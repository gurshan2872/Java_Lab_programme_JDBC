import java.sql.*;

public class Lab_43_46_JdbcMetadataDemo {

    public static void main(String[] args) {
        DBUtil.initSchema(); // creates tables / sample data if missing
        try (Connection con = DBUtil.getConnection()) {

            // 1. DatabaseMetaData
            DatabaseMetaData dbMeta = con.getMetaData();
            System.out.println("--- Database Metadata ---");
            System.out.println("DB Product: " + dbMeta.getDatabaseProductName());
            System.out.println("DB Version: " + dbMeta.getDatabaseProductVersion());
            System.out.println("Driver Name: " + dbMeta.getDriverName());
            System.out.println("Driver Version: " + dbMeta.getDriverVersion());

            // 2. ResultSetMetaData
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM Student");
            ResultSetMetaData rsMeta = rs.getMetaData();

            int colCount = rsMeta.getColumnCount();
            System.out.println("\n--- ResultSet Metadata (Columns: " + colCount + ") ---");
            for (int i = 1; i <= colCount; i++) {
                System.out.println("Column " + i + ": " + rsMeta.getColumnName(i) +
                                   " | Type: " + rsMeta.getColumnTypeName(i) +
                                   " | Table: " + rsMeta.getTableName(i));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
