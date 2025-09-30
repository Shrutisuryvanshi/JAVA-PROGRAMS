package Assignment4;
import java.sql.*;

public class JButtonDemo {
    public static void main(String[] args) {
        String jdbcUrl = "jdbc:oracle:thin:@localhost:1521/orclpdb";
        String username = "MYUSER";
        String password = "mypass";

        try {
            // Load the Oracle JDBC driver
            Class.forName("oracle.jdbc.driver.OracleDriver");

            // Connect to Oracle
            Connection con = DriverManager.getConnection(jdbcUrl, username, password);
            System.out.println("Connected successfully.");

            // Query the employees table
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM employees");

            while (rs.next()) {
                System.out.println(rs.getInt(1) + " " + rs.getString(2));
            }

            rs.close();
            stmt.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();  // ❗️SHOW ME THIS OUTPUT
        }
    }
}
