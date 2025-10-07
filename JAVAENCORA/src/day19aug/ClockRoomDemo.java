package day19aug;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
public class ClockRoomDemo {
	public static void main(String[] args) {
//		ExecutorService es=Executors.newFixedThreadPool(2);
//		ClockRoom cr=new ClockRoom();
//		es.execute(()->{
//			cr.setLuggage(new Luggage("salman khan"));
//			try {Thread.sleep(5000);}catch(Exception e) {}
//			Luggage lug=cr.getLuggage();
//			System.out.println(lug);
//			cr.getLuggage();
//			cr.setLuggage(new Luggage("salman khan"));
//			System.out.println(cr.getLuggage());
//		});
//		es.execute(()->{
//			cr.setLuggage(new Luggage("sharukh khan"));
//			try {Thread.sleep(1000);}catch(Exception e) {}
//			Luggage lug=cr.getLuggage();
//			System.out.println(lug);
//		});
//		es.shutdown();
//	}
		
		
		ExecutorService a=Executors.newFixedThreadPool(1);
		Airport delhiAirport=new Airport();
		a.execute(()->{
			delhiAirport.setLuggage(new Luggage("romil"));
		});
		}
		
}
class ClockRoom{
	private static ThreadLocal<Luggage> tlocal=new ThreadLocal<Luggage>();
	public void setLuggage(Luggage luggage) {
		Luggage lg=tlocal.get();
		if(lg==null) {
			tlocal.set(luggage);
		}
		else {
			System.out.println("already luggage set...");
		}
	}
	public Luggage getLuggage() {
		Luggage lg=tlocal.get();  
		if(lg==null) {
			System.out.println("no luggage for this thread...");
			return null;
		}
		else {
			tlocal.remove();
			return lg;
		}
	}
}

class Airport{
	private static ThreadLocal<Luggage> localThread=new ThreadLocal<Luggage>();
	public void  setLuggage(Luggage l) {
		Luggage a=localThread.get();
		
		if(a==null) {
			localThread.set(l);
		}
		else {
			System.out.println("luggage is already set .....");
		}
	}
	
	public Luggage getLyggage() {
		Luggage b=localThread.get();
		if(b!=null) {
			localThread.remove();
			return b; 		
			
		}else {
			System.out.println("no luggage found....");
			return null;
		}
	}
	
}


class Luggage {
	String name;
	public Luggage(String name ) {
		this.name=name;
	}
	@Override
	public String toString() {
		return "Luggage "+this.name;
	}
}





