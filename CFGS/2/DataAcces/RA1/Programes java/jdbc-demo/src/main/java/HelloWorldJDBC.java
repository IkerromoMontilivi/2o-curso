import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class HelloWorldJDBC {
	public static void main(String[] args) throws SQLException {
		String connectionUrl = "jdbc:mysql://localhost:3306/hospital?serverTimezone=UTC";
		Connection con =  DriverManager  .getConnection(connectionUrl,  "root", ""); 
		if (con!=null) System.out.println("CONNECTED TO HOSPITAL"); 
		
		Statement  st  =  con  .  createStatement  (); 
		//for DDL and DML (except SELECT) 
		//n contains the number of rows affected except in DML sentences that returns 0 
		//for SELECT queries a ResultSet instance is returned. 
		String sSql = "SELECT * FROM hospital"; 
		ResultSet  rS=  st.executeQuery  (sSql);  // returns a  ResultSet that is a JDBC cursor. 
		while (rS.next()) {
		    System.out.println(
		        rS.getInt(1) + " - " +
		        rS.getString(2) + " - " +
		        rS.getString(3) + " - " +
		        rS.getString(4) + " - " +
		        rS.getString(5)
		    );
		}
	}
}
