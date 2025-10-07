package day28aug;


import java.sql.Connection;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class JDBCDemo5 {
	public static void main(String[] args) {
		ExecutorService es=Executors.newFixedThreadPool(2);
		
		es.execute(()->{
			try {
				Connection con=ConnectionPool.getConnection();
				System.out.println("Thread1..:"+con);
				ConnectionPool.closeConnection(new Exception());
				con=ConnectionPool.getConnection();
				System.out.println("Thread1..:"+con);
			}catch(Exception e) {e.printStackTrace();}
		});
		es.execute(()->{
			try {
				Connection con=ConnectionPool.getConnection();
				System.out.println("Thread2..:"+con);
				Thread.sleep(5000);
				System.out.println("Thread2..:"+con);
			}catch(Exception e) {e.printStackTrace();}
		});
		es.shutdown();
	}
}