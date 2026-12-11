# Java Lab Programs (Labs 1 to 60)

Simple, beginner-friendly Java implementations covering Collections, Multithreading, JDBC, Lambda Expressions, Stream API, Generics, and File Handling.

## How to Run
1. For **non-JDBC programs** (Labs 1–27 and 50–60):
   ```bash
   javac Lab_01_03_CollectionsRecordManager.java
   java Lab_01_03_CollectionsRecordManager
   ```
2. For **database-connected programs** (Labs 1-3, 28-51, 56-60):
   - All of them share `DBUtil.java`, so compile it together:
     ```bash
     javac *.java
     java -cp ".:mysql-connector-j.jar" Lab_01_03_CollectionsRecordManager
     ```
     (on Windows use `;` instead of `:` in the classpath)
   - Start MySQL and edit the defaults at the top of `DBUtil.java` (URL, USER, PASS), or override them:
     `java -Ddb.url=jdbc:mysql://localhost:3306/college_db -Ddb.user=root -Ddb.pass=root -cp ".:mysql-connector-j.jar" Lab_xx`
   - The `college_db` database and the `Student`, `Accounts` and `Employee` tables are created automatically on first run.
   - Ensure the MySQL Connector/J `.jar` is in your classpath.

| Lab | What is connected to JDBC |
|-----|---------------------------|
| 1-3 | Collections record manager loads/saves/updates/deletes `Student` rows |
| 50-51 | Employees are loaded from the `Employee` table |
| 56-57 | Collectors analytics run on students read from the database |
| 58-60 | CSV data is stored in the DB, updated with SQL, then exported back to CSV |
| 28-49 | Existing JDBC labs, now using the shared `DBUtil` connection |

Labs 4-27 (threads, executors) and 52-55 (stream basics) have no stored data, so they are unchanged.
