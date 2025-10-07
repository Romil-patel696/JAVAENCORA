package day19aug;

import java.util.Scanner;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
/*
 * When their is a circular dependency between two synchronized
 * blocks, then dead lock occurs...
 */
public class DeadLockDemo {
	public static void main(String[] args) {
		ExecutorService es=Executors.newFixedThreadPool(2);
		Crane russia=new Crane();
		Frog ukraine=new Frog();
		es.execute(()->{Scanner sc=new Scanner(System.in);
			russia.eat(ukraine);
		});
		es.execute(()->{
			ukraine.escape(russia);
		});		
		es.shutdown();
	}
}

class Crane{
	synchronized public void eat(Frog frog) {
		frog.leave();
	}
	synchronized public void leave() {//will be called by frog
		
	}
}

class Frog{
	synchronized public void escape(Crane c) {
		System.out.println();
		System.out.println();
		System.out.println();
		System.out.println();
//		Scanner sc=new Scanner(System.in);
//		String str=sc.nextLine();
//		System.out.println(str);
		
		c.leave();
		System.out.println("swaha.........");
	}
	synchronized public void leave() {//will be called by crane
		
	}
}