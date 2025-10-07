package day25Aug;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class JDBCDemo2 {
	public static void main(String[] args) {
		try(Connection con=
				DriverManager.getConnection
				("jdbc:mysql://localhost/encrp","root","Encora@12345");) {
			Statement stmt=con.createStatement();
			String sql="select * from employee";
			
			ResultSet rs= stmt.executeQuery(sql);
			while(rs.next()) {
//				System.out.println(rs.getString("id"));
				System.out.println(rs.getString("name"));
			}
			
//			sql="update employees set deptid=300";
//			int i=stmt.executeUpdate(sql);
//			System.out.println("No of rows updated..:"+i);
//			
//			//sql="create table users(uid int(5), flag int(1))";
//			sql="select * from users";
//			System.out.println(stmt.execute(sql));
			
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
}
