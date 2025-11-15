public class NotesJDBC {

    /*
========================================================
              JDBC (Java Database Connectivity)
========================================================

1) Introduction
---------------
- JDBC is an API in Java used to connect and interact with databases.
- Full form: Java Database Connectivity.
- It provides a standard way to execute SQL queries using Java.

Steps (JDBC workflow):
  1. Import the JDBC package.
  2. Load & Register the driver (Class.forName()) → older style.
  3. Establish Connection (DriverManager.getConnection()).
  4. Create Statement (Statement / PreparedStatement).
  5. Execute SQL queries (execute, executeUpdate, executeQuery).
  6. Process the ResultSet.
  7. Close the connection.

--------------------------------------------------------

2) Connecting Java with DB
---------------------------
- Use Connection object.
- Example:
  Connection con = DriverManager.getConnection(url, user, pass);

- URL format differs by DB:
  * MySQL → jdbc:mysql://localhost:3306/dbname
  * SQL Server → jdbc:sqlserver://localhost:1433;databaseName=dbname
  * Oracle → jdbc:oracle:thin:@localhost:1521:xe

--------------------------------------------------------

3) Executing and Processing Queries
-----------------------------------
- Using Statement:
    Statement st = con.createStatement();
    ResultSet rs = st.executeQuery("SELECT * FROM student");

- Processing:
    while(rs.next()) {
        int id = rs.getInt("id");
        String name = rs.getString("name");
    }

--------------------------------------------------------

4) Fetching All Records
------------------------
- Use SELECT query with ResultSet.
- Iterate with while(rs.next()).
- Can fetch by column index or column name.

--------------------------------------------------------

5) CRUD Operations
-------------------
- Create (INSERT)
- Read (SELECT)
- Update (UPDATE)
- Delete (DELETE)

- Example:
  * INSERT → st.executeUpdate("insert into student values(1,'John',80)");
  * SELECT → st.executeQuery("select * from student");
  * UPDATE → st.executeUpdate("update student set marks=90 where id=1");
  * DELETE → st.executeUpdate("delete from student where id=1");

--------------------------------------------------------

6) Problems with Statement
---------------------------
- Vulnerable to SQL Injection.
- Harder to reuse queries with parameters.
- Less efficient because SQL is compiled every time.

--------------------------------------------------------

7) PreparedStatement
---------------------
- Solves SQL Injection problem.
- Precompiled → faster for repeated execution.
- Allows placeholders (?) for parameters.

- Example:
  String sql = "insert into student values (?, ?, ?)";
  PreparedStatement ps = con.prepareStatement(sql);
  ps.setInt(1, 1);
  ps.setString(2, "Ritesh");
  ps.setInt(3, 85);
  ps.executeUpdate();

--------------------------------------------------------

8) Interview Questions & Answers
--------------------------------

Q1: What is JDBC?
A1: JDBC is an API in Java that allows Java programs to interact with relational databases.

Q2: What are the steps in JDBC?
A2: Import package → Load driver → Create connection → Create statement → Execute query → Process result → Close connection.

Q3: Difference between Statement and PreparedStatement?
A3:
    - Statement: Executes static SQL, prone to SQL Injection.
    - PreparedStatement: Uses placeholders (?), prevents injection, precompiled → faster.

Q4: What are CRUD operations in JDBC?
A4: Create (Insert), Read (Select), Update, Delete.

Q5: What is ResultSet?
A5: It is an object that stores the result of a SELECT query and allows navigation through rows.

Q6: Can JDBC connect to any database?
A6: Yes, as long as the database vendor provides a JDBC driver.

Q7: What is SQL Injection and how to prevent it?
A7: SQL Injection is when malicious SQL is injected via user input.
    Prevent using PreparedStatement instead of Statement.

Q8: What is the difference between execute(), executeUpdate(), and executeQuery()?
A8:
    - execute() → returns boolean (true if result is ResultSet).
    - executeQuery() → used for SELECT, returns ResultSet.
    - executeUpdate() → used for INSERT/UPDATE/DELETE, returns number of rows affected.

--------------------------------------------------------
END OF NOTES
========================================================
*/

}
