package day28aug;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
//
//public class JDBCDemo6 {
//public JDBCDemo6() {
//	// TODO Auto-generated constructor stub
//}
//public static void main(String[] args) {
//	try {
//		Connection con=ConnectionPool.getConnection();
////		con.getAutoCommit();
//		Statement stmt=con.createStatement();
//		ResultSet res=stmt.executeQuery("select * from employee");
//		while(res.next()) {
//			
//			System.out.println(res.getString("name"));
//			System.out.println(res.getInt("salary"));
//			System.out.println(res.getInt("empId"));
//		}
//		
//		
//		
//		PreparedStatement prep=con.prepareStatement("update employee set salary=? where empId=?");
//		prep.setInt(1, 1500);
//		prep.setInt(2, 123);
//		prep.executeUpdate();
//		
////		con.commit();
//		
//		
//		ResultSet res1=stmt.executeQuery("select * from employee");
//		while(res1.next()) {
//			
//			System.out.println(res1.getString("name"));
//			System.out.println(res1.getInt("salary"));
//			System.out.println(res1.getInt("empId"));
//		}
//		
//	}
//	catch(Exception e) {
//		System.out.println(e);
//	}
//}
//}


public class JDBCDemo6 {
public JDBCDemo6() {
	// TODO Auto-generated constructor stub
}
public static void main(String[] args) {
	Connection con=ConnectionPool.getConnection();
	try {
	
	//con.setAutoCommit(false);
	PreparedStatement ps=
			con.prepareStatement("update employee set salary=? where empId=?");
	ps.setInt(1, 10000);
	ps.setInt(2, 1234);

	ps.executeUpdate();
	
	//con.commit();
	}catch(Exception e) {
		e.printStackTrace();
		try{ConnectionPool.closeConnection(e);}catch(Exception ee) {ee.printStackTrace();}
		//try{con.rollback();}catch(Exception ee) {ee.printStackTrace();}
	}finally {
		System.out.println("finally called...");
		try{ConnectionPool.closeConnection(null);}catch(Exception ee) {ee.printStackTrace();}
	}
}
}







