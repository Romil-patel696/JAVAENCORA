package DAY1;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
public class MainSinglton {
	public static void main(String[] args) {
		ExecutorService es=Executors.newFixedThreadPool(2);
		es.execute(()->{
			MySingleTon obj=MySingleTon.newInstance();
			System.out.println(obj);
//			synchronized(MySingleTon2.class) {
//				MySingleTon2.met();
//			}
			MySingleTon2 obj21=MySingleTon2.met();
			System.out.println(obj21);
		});
		es.execute(()->{
			MySingleTon obj2=MySingleTon.newInstance();
			System.out.println(obj2);
//			synchronized(MySingleTon2.class) {
//				MySingleTon2.met();
//			}
			MySingleTon2 obj21=MySingleTon2.met();
			System.out.println(obj21);
		});
		es.shutdown();
	}
}
//CREATIONAL PATTERNS
//Factory pattern, abstract factory pattern, factory method pattern
//builder pattern, prototype pattern, singleton pattern
//singleton
class MySingleTon{
	private MySingleTon() {
		//initialization logic i can keep here...
	}
	private static MySingleTon obj;
	synchronized public static MySingleTon newInstance() {
		if(obj==null) {
			obj=new MySingleTon();
		}
		return obj;
	}
}
class MySingleTon2{
	private static MySingleTon2 obj;
	private MySingleTon2() {
		
	}
	static {
		//initialization logic is kept here...
	}
//	synchronized public static void met() {}
	synchronized public static void met2() {}
	//outside - synchronized(MySingleTon2.class){}
	synchronized public static MySingleTon2 met() {
		if(obj==null) {
			obj=new MySingleTon2();
		}
		return obj;
	}
}