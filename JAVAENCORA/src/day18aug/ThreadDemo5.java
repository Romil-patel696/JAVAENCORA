package day18aug;
public class ThreadDemo5 {
	public static void main(String[] args) {
		// demon thread make  
		Thread t=new Thread(()->{
			while(true) {
				System.out.println("daemon thread running...");
				try {Thread.sleep(1000);}catch(Exception e) {}
			}
		});
		t.setDaemon(true);
		t.start();
		
		
		
		Thread t2=new Thread(()->{
			while(true) {
				System.out.println("non deamon thread...");
				try {Thread.sleep(1000);}catch(Exception e) {}
			}
		});
		t2.start();
		
		try {Thread.sleep(10000);}catch(Exception e) {}
		System.out.println("main thread completed....");
		System.exit(0);
	}
}