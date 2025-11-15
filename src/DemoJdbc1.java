import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class DemoJdbc1 {
    public static void main(String[] args) throws Exception {

/*
import package
load and register
create connection
create statement
execute statement
process the results
close


*/

        String url = "jdbc:sqlserver://localhost:1433;" +
                "instanceName=SQLEXPRESS;" +   // <-- Apna SQL Server instance
                "databaseName=master;" +       // <-- Database name (better use your own DB)
                "encrypt=false;" +
                "trustServerCertificate=true;";
        String user = "sa";      // SQL Server user
        String pass = "6031";
        // String sql = "insert into student values (5, 'John', 48)";
         //String sql = "update student set std_name = 'Ashutosh' where stdid = 5";
        String sql = "delete from student where stdid = 5";
        // Class.forName("org.postgresql.Driver");
        Connection con = DriverManager.getConnection(url, user, pass);
        System.out.println("Connection established");
        Statement st = con.createStatement();
        st.execute(sql);




        con.close();
        System.out.println("Connection closed");


    }
}