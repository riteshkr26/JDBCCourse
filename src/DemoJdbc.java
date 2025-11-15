import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class DemoJdbc {
    public static void main(String[] args) {
        // Connection details (SQL Server)
        String url = "jdbc:sqlserver://localhost:1433;" +
                "instanceName=SQLEXPRESS;" +   // <-- Apna SQL Server instance
                "databaseName=master;" +       // <-- Database name (better use your own DB)
                "encrypt=false;" +
                "trustServerCertificate=true;";
        String user = "sa";      // SQL Server user
        String pass = "6031";    // SQL Server password

        try {
            // Load Driver
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");

            // Create Connection
            Connection con = DriverManager.getConnection(url, user, pass);
            System.out.println("✅ Connection established");

            Statement st = con.createStatement();

            /*
             * -------- CODE 1 (First Student Name by ID) --------
             * Get student name where sid = 1
             */
            String sql1 = "SELECT std_name FROM Student WHERE stdid = 1";
            ResultSet rs1 = st.executeQuery(sql1);
            if (rs1.next()) {
                String name = rs1.getString("std_name");
                System.out.println("Student with stdid=1 → " + name);
            }

            /*
             * -------- CODE 2 (All Students Loop) --------
             * Get all rows from Student table
             */
            String sql2 = "SELECT * FROM Student";
            ResultSet rs2 = st.executeQuery(sql2);
            System.out.println("\n📋 Full Student Table:");
            while (rs2.next()) {
                int id = rs2.getInt(1);       // sid
                String sname = rs2.getString(2); // sname
                int marks = rs2.getInt(3);    // marks
                System.out.println(id + " - " + sname + " - " + marks);
            }

            /*
             * -------- CODE 3 (Your Custom Query Place) --------
             * Example: Top 5 Students
             */
            String sql3 = "SELECT TOP 5 stdid, std_name, marks FROM Student ORDER BY marks DESC";
            ResultSet rs3 = st.executeQuery(sql3);
            System.out.println("\n🏆 Top 5 Students by Marks:");
            while (rs3.next()) {
                System.out.println(rs3.getInt("stdid") + " - " +
                        rs3.getString("std_name") + " - " +
                        rs3.getInt("marks"));
            }

            // Close connection
            con.close();
            System.out.println("🔒 Connection closed");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
