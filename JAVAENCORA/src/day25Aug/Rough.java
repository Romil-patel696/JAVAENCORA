package day25Aug;

import java.sql.*;


public class Rough {
  public static void main(String []args) {
	  String url="jdbc:mysql://localhost/encrp";
	  String user="root";
	  String password="Encora@12345";
	try(
			Connection con=DriverManager.getConnection(url, user, password);		
			){
		
//		A Statement object is used to send SQL queries to the database.
//		You create it from a Connection.
		
//			There are three main methods to run SQL:
//			executeQuery(sql) → runs SELECT statements (returns data).
//			executeUpdate(sql) → runs INSERT, UPDATE, DELETE , DDL (like CREATE TABLE).(returns number of rows affected)., eg . int rowsAffecteted = smt.executeUpdate(_query_);
//			execute(sql) → runs any SQL, returns true if a result set is produced.
		
		
		Statement stmt=con.createStatement();
		
//		ResultSet
//		Represents the rows and columns returned by the database.
//		Think of it as a cursor pointing before the first row.
//		You call rs.next() to move to the next row.
//		For each row, you can fetch column values:
			
// //CODE		ResultSet rs=stm.executeQuery("Select * from employee");
		
		
//			rs.next() returns:
//			true → if there is another row.
//			false → if no more rows exist.
		
		// use getString(), getInt(), to get the cell data and store in teh same formate using rs (which is a row1) , 
		// eg . rs.getInt("id"). getString("name").....
		
		
//	//CODE	while(rs.next()) {
//			
//		}
		
		int rowsAffected = stmt.executeUpdate(
			    "CREATE TABLE Student(" +
			    "name VARCHAR(50), " +
			    "rollNo INT PRIMARY KEY, " +
			    "age INT, " +
			    "emailId VARCHAR(100) UNIQUE, " +
			    "phoneNo BIGINT UNIQUE)"
			);
			System.out.println("Table created, rows affected: " + rowsAffected);

			int rowUp2 = stmt.executeUpdate(
			    "INSERT INTO Student(name, rollNo, age, emailId, phoneNo) VALUES" +
			    "('romil', 12345, 23, 'romil@gmail.com', 8776338376)," +
			    "('romilPatel', 12346, 24, 'romfdfil@gmail.com', 8776338345)," +
			    "('romiskfjl', 12349, 25, 'romidssddsl@gmail.com', 8776338678)"
			);
			System.out.println("Total rows inserted: " + rowUp2);

			ResultSet res = stmt.executeQuery("SELECT * FROM Student");

			while(res.next()) {
			    System.out.println("name : " + res.getString("name"));
			    System.out.println("age : " + res.getInt("age"));
			    System.out.println("rollNo : " + res.getInt("rollNo"));
			    System.out.println("emailId : " + res.getString("emailId"));
			    System.out.println("phoneNo : " + res.getLong("phoneNo"));
			    System.out.println("---------------------------");
			}

		
		
	}
	catch(Exception e) {
		System.out.println("error occured  " + e);
	}
	  
  }
}
