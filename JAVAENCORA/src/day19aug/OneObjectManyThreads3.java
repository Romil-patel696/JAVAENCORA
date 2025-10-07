package day19aug;


import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class OneObjectManyThreads3 {
	public static void main(String[] args) {
		ExecutorService es=Executors.newFixedThreadPool(5);
		es.execute(()->{
				Thread.currentThread().setName("red");
				// flow from 1-2 -3 must go the same way ..
				Colleges.admission.table1();
				Colleges.admission.table2();
				Colleges.admission.table3();
		});
		es.execute(()->{
			Thread.currentThread().setName("blue");
			Colleges.admission.table1();
			Colleges.admission.table2();
			Colleges.admission.table3();
		});
		es.execute(()->{
			Thread.currentThread().setName("green");
			Colleges.admission.water();
			Colleges.admission.table1();
			Colleges.admission.table2();
			Colleges.admission.table3();
		});
		es.execute(()->{
			Thread.currentThread().setName("yellow");
			Colleges.admission.table1();
			Colleges.admission.table2();
			Colleges.admission.table3();
		});
		es.execute(()->{
			Thread.currentThread().setName("brown");
			Colleges.admission.table1();
			Colleges.admission.table2();
			Colleges.admission.table3();
		});
		es.shutdown();
	}
}
class Colleges{
	static CounsellingHall admission=new CounsellingHall();
}
//counselling hall have three chair and every one have to move from each chair , 
//each chair have different work , there is a water coller where people can drink water , but then out
//of queue ,  people are waiting in queue whaen there is  a empty chair they can occupy the chair..

class CounsellingHall{
	synchronized public void table1() {
		String name=Thread.currentThread().getName();
		System.out.println(name+" is in table 1");
		try {Thread.sleep(3000);}catch(Exception e) {}
		System.out.println(name+" is out of table 1");
	}
	synchronized public void table2() {
		String name=Thread.currentThread().getName();
		System.out.println(name+" is in table 2");
		try {Thread.sleep(1000);}catch(Exception e) {}
		System.out.println(name+" is out of table 2");
	}
	synchronized public void table3(){
		String name=Thread.currentThread().getName();
		System.out.println(name+" is in table 3");
		try {Thread.sleep(5000);}catch(Exception e) {}
		System.out.println(name+" is out of table 3");
	}
	public void water() {
		String name=Thread.currentThread().getName();
		System.out.println(name+" is drinking water");
		try {Thread.sleep(500);}catch(Exception e) {}
		System.out.println(name+" is out of drinking water");
	}
}
