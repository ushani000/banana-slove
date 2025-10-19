import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class sqlConnection{
	public static void main(String[]args) throws ClassNotFoundException, SQLException{
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/bananagame","root","1234");
		
		System.out.println("connection created");
		
		con.close(); 
		
		
		
		
	}
}
