package Assignment5;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
public class OracleConnection {

	public static void main(String[] args) throws SQLException, ClassNotFoundException {
		//Load the JDBC Driver
		Class.forName("oracle.jdbc.driver.OracleDriver");
		//Connection object
		Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521/orclpdb","MYUSER","mypass");
//JDBC object for statement
		Statement st=con.createStatement();
		//Write query
		String query="select *from employees";
		
		//create JDBC ResultSet object
		ResultSet rs=st.executeQuery(query);
		while(rs.next()) {
			System.out.println(rs.getInt(1)+" "+rs.getString(2));
		}
		rs.close();
		st.close();
		con.close();
		
		}
	}



