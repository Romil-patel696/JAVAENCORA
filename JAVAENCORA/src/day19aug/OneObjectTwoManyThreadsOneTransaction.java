package day19aug;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class OneObjectTwoManyThreadsOneTransaction {
	public static void main(String[] args) {
		ExecutorService es=Executors.newFixedThreadPool(2);
		Gun bofors=new Gun();
		es.execute(()->{
			Thread.currentThread().setName("Thread 1");
			for(int i=0;i<5;i++) {
				System.out.println("thread1 called for filling"+ (i+1) +"times");
				bofors.fillGun();
			}
		});
		es.execute(()->{
			for(int i=0;i<5;i++) {
				Thread.currentThread().setName("Thread 2");
				System.out.println("thread2 called for shooting." + (i+1)+"times");
				bofors.shootGun();
			}
		});
		es.shutdown();
	}
}

class Gun{
	boolean flag=false;
	synchronized public void fillGun() {
		if(flag) {
			try{wait();}catch(Exception e) {}
		}
		System.out.println(Thread.currentThread().getName() +"Fill the gun.....");
		flag=true;
		notify();
	}
	synchronized public void shootGun() {
		if(!flag) {
			try{wait();}catch(Exception e) {}
		}
		System.out.println(Thread.currentThread().getName() +"Fill the gun.....");
		System.out.println("shoot the gun.....");
		flag=false;
		notify();
	}
}
