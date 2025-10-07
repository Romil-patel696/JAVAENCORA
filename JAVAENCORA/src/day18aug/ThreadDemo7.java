package day18aug;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
public class ThreadDemo7{
		
		public static void main(String[] args) {
			ExecutorService es=Executors.newFixedThreadPool(3);
			
			es.execute(()->{
					System.out.println("Hello");
					
			});
			es.execute(()->{
				try {
					Thread.sleep(3000);
				}
				catch(Exception e) {
					
				}
				System.out.println("World");
				
			});
			
			es.execute(()->{
				System.out.println("Encora");
				
			});
			
			es.shutdown();
			
			System.out.println("main thread ready to serve...");
			
			//Hello
//			main thread ready to serve...
//			Encora
//			World
			
			//this out[ut is not expected  main thread shoul execute then .... 
		}
	}
