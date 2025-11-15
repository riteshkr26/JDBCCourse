import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class DemoJdbc2 {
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

        int stdid = 10;
        String std_name = "Jasmine";
        int marks = 52;

        String url = "jdbc:sqlserver://localhost:1433;" +
                "instanceName=SQLEXPRESS;" +   // <-- Apna SQL Server instance
                "databaseName=master;" +       // <-- Database name (better use your own DB)
                "encrypt=false;" +
                "trustServerCertificate=true;";
        String user = "sa";      // SQL Server user
        String pass = "6031";

        String sql = "insert into student values (?,?,?)";


        Connection con = DriverManager.getConnection(url, user, pass);
        PreparedStatement st = con.prepareStatement(sql);
        st.setInt(1, stdid);
        st.setString(2, std_name);
        st.setInt(3, marks);
        st.execute();


        con.close();


    }
}