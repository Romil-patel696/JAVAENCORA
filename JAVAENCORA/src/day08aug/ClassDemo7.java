package day08aug;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
public class ClassDemo7 {
	public static void main(String[] args) {
		ExecutorService es=Executors.newFixedThreadPool(2);
		es.execute(()->{//thread 1
			MyResource obj=MyResource.newInstance();
			System.out.println(obj);
		});
		es.execute(()->{//thread 2
			MyResource obj2=MyResource.newInstance();
			System.out.println(obj2);
		});
		es.shutdown();		
	}
}
//SingleTon
class MyResource{
	private MyResource() {
		
	}
	private static MyResource obj;
	/*
	 * Rules of Static are
	 * 1. Static variable are initialized by JVM
	 * 2. Static variables and methods are directly accessed by
	 * class name.
	 * 3. static methods can only access static members
	 * 4. static block is called when the static method is invoked
	 * (only once)
	 */
	synchronized public static MyResource newInstance() {
		if(obj==null) {
			obj=new MyResource();
		}
		return obj;
	}
}