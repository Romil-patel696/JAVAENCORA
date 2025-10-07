package day25Aug;


import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class JDBCDemo4 {
	public static void main(String[] args) {
		
		 String url="jdbc:mysql://localhost/encrp";
		  String user="root";
		  String password="Encora@12345";
		try(Connection con=
				DriverManager.getConnection
				(url,user,password);){
			
			// created a procuder in mySqlCommandLine --> see at last of this code section, that is run in cmd and we here run teh proc1()
			CallableStatement cs=con.prepareCall("{call proc1()}");	
			cs.execute();
			
			
			
			//===================
			// code to check if delimiter and procedure worked or not by reading teh values form em[loyee table , 
//			Statement stmt=con.createStatement();
//			ResultSet res=stmt.executeQuery("select * from employee");
//			
//			
//			while(res.next()) {
//			    System.out.println("name : " + res.getString("name"));
//			    System.out.println("age : " + res.getInt("age"));
//			 
//			    System.out.println("empId : " + res.getInt("empId"));
//			    System.out.println("salary : " + res.getInt("salary"));
//			    System.out.println("---------------------------");
//			}
			
			
			//=======================
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
}



// thsi code should be run on cmd of sql ,   -> and // other is syntax dont copy and paste ...  first create procudure and then write what it do ..  "->" this comes auto ..
// my employee -->  name       | salary | empId | age
//mysql> delimiter //
//mysql>create procedure proc1()
//    -> begin
//    -> insert into employee value ("dshgf", 4654, 23, 34);
//    -> insert into employee value ("sfhg", 34673, 34, 57);
//    -> end;
//    -> //

// imp ..