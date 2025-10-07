package day28aug;

import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Optional;
import java.util.Properties;

public class ConnectionPool {
	private static ThreadLocal<Connection> tlocal=new ThreadLocal<>();
	private static Connection con;
	private static Properties prop;
	static {
		prop=new Properties();
		try {
		prop.load(new FileInputStream("configDb.properties"));
		}catch(Exception e) {e.printStackTrace();}
	}
	synchronized public static Connection getConnection()throws Exception {
			con=tlocal.get();
			Optional.ofNullable(con);
			if(con==null) {
//				String url="jdbc:mysql://localhost/encrp";
//				String username="root";
//				String password="Encora@12345";
				String url=prop.getProperty("url");
				String username=prop.getProperty("username");
				String password=prop.getProperty("password");
				con=DriverManager.getConnection(url,username,password);
			}
			return con;
	}
	synchronized public static void closeConnection()throws Exception {
		con=tlocal.get();
		if(con!=null) {
			con.close();
			tlocal.remove();
		}
	}
}

//
//public class ConnectionPool {
//	private static ThreadLocal<Connection> tlocal=new ThreadLocal<>();
//	private static Connection con;
//	private static Properties prop;
//	static {
//		prop=new Properties();
//		try {
//		prop.load(new FileInputStream("configDb.properties"));
//		}catch(Exception e) {e.printStackTrace();}
//	}
//	synchronized public static Connection getConnection() {
//			con=tlocal.get();
//			//Optional.ofNullable(con)
//			if(con==null) {
//				String url=prop.getProperty("url");
//				String username=prop.getProperty("username");
//				String password=prop.getProperty("password");
//				try {
//				con=DriverManager.getConnection(url,username,password);
//				con.setAutoCommit(false);
//				tlocal.set(con);
//				}catch(Exception e) {
//					e.printStackTrace();
//				}
//			}
//			return con;
//	}
//	synchronized public static void closeConnection(Exception ex)throws Exception {
//		con=tlocal.get();
//		System.out.println(con);
//		if(con!=null) {
//			if(ex==null) {
//				System.out.println("commit called...");
//				con.commit();				
//			}
//			else {
//				System.out.println("roll back called...");
//				con.rollback();
//			}
//		con.close();
//		tlocal.remove();
//		}
//	}
//}