package day25Aug;


import java.sql.Connection;
import java.sql.DriverManager;

public class JDBCDemo1 {
	public static void main(String[] args) {
		//JDBC Connection
		/*
		 * Step 1 - Register the Driver
		 * Step 2 - Establish Connection
		 * Step 3 - create a sql statement
		 * Step 4 - Execute and Process
		 */
		//Connection con=null;
//		Anything you declare inside try(...) must implement the interface AutoCloseable (or Closeable).
//		Connection implements AutoCloseable, so when the block ends, Java automatically calls con.close() for you.
		// either we will be doing this in finally block 
		try(
//				Connection con = DriverManager.getConnection(url, user, pass);
				Connection con=DriverManager.getConnection("jdbc:mysql://localhost/encrp","root","Encora@12345");
				) {
			
//			Class.forName("com.mysql.cj.jdbc.Driver");
			
			System.out.println("connection  is made "+con);
			
		}catch(Exception e) {
			e.printStackTrace();
		}
//		}finally {
//			try{con.close();}catch(Exception e) {}
//		}
	}
	
//	Connection con=DriverManager.getConnection("jdbc:mysql://localhost/encrp","root","Encora@12345");
}
