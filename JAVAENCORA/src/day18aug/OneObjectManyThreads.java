package day18aug;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
// object synchronized so only one thread acan accesss the object at one time , see teh example of methlod synchronized...
public class OneObjectManyThreads {
	public static void main(String[] args) {
		ExecutorService es=Executors.newFixedThreadPool(2);
		ReservationCounter central=new ReservationCounter();
		
		es.execute(()->{
			Thread.currentThread().setName("sharukh khan");
			synchronized(central) {
				central.bookTicket(500);
				central.giveChange();
			}
			
			//central.water();
		});
		es.execute(()->{
			Thread.currentThread().setName("salman khan");
			synchronized(central) {
			central.bookTicket(1000);
			central.giveChange();
			}
		});
		
		es.shutdown();
	}
}
class ReservationCounter{
	int amt;
	 public void bookTicket(int amt) {
		this.amt=amt;
		Thread t=Thread.currentThread();
		String name=t.getName();
		try {Thread.sleep(1000);}catch(Exception e) {}
		System.out.println("Ticket booked by..:"+name+" for"+this.amt);
		System.out.println(name+" booking ticket for ..:"+this.amt);
		try {Thread.sleep(5000);}catch(Exception e) {}
	}
	 public void giveChange() {
		Thread t=Thread.currentThread();
		String name=t.getName();
		System.out.println("Change given to...:"+name+":"+(amt-100));
		System.out.println(name+" is given the change..:"+(amt-100));
	}
	 public void water() {
		System.out.println("water called...:");
	}
}