package day18aug;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
//public class ThreadDemo1 {
//	public static void main(String[] args)throws Exception {
//		ExecutorService es=Executors.newFixedThreadPool(2);
//		met();//first line//first line,  <-- this blocks for 3 second
//		//new Thread(new Thread1Work());
//		es.execute(new Thread1Work());
//		
//		
//		
//		es.execute(new Thread2Work());
//		es.shutdown();
//	}
//static void met() throws Exception{
//	Thread.currentThread().sleep(3000);
//	System.out.println("first line..");
//}
//static int met2()throws Exception {
//	Thread.currentThread().sleep(3000);
//	return 1;
//}
//}
//
//class Thread1Work implements Runnable{
//	@Override
//	public void run() {
//		try{
//			System.out.println("second line..:"+ThreadDemo1.met2());
//		}catch(Exception e) {}
//		}
//}
//class Thread2Work implements Runnable{
//	@Override
//	public void run() {
//		System.out.println("third line....");
//	}
//}
//// code not working as expected [it shoudld print third then secoind and in last teh first..] because main thread is not removing lock for teh chiled thread to be executed ...
// main thread blocking the execution of teh other child threads ..
// met(); in the main  makes the main thread sleep for 3 seconds. During this time, the child threads (Thread1Work & Thread2Work) haven’t even been submitted yet, because es.execute(...) is called only after met() completes.
//(after ~3s) first line..
//second line..:1
//third line...

//After submitting tasks, you call es.shutdown(). This just prevents new tasks from being submitted. It does not make the main thread wait for worker threads. If main exited earlier, the program could terminate before tasks finish.

//Thread.sleep(), inside main delays task submission, not just execution.

// corrected code


public class ThreadDemo1 {
    public static void main(String[] args) throws Exception {
        ExecutorService es = Executors.newFixedThreadPool(2);

        //Submit met() also as a task so it doesn’t block main
        es.execute(new Thread1Work());// 3 sec wait
        es.execute(new Thread2Work());
//        es.execute(() -> {
//        	try {
//        		met();
//        	} catch (Exception e) {}
//        });
        met();
        es.shutdown();
        
    }

    static void met() throws Exception {
    	System.out.println("first line 1..");
        Thread.sleep(4000);
        System.out.println("first line 2..");
    }

    static int met2() throws Exception {
        Thread.sleep(3000);
        return 1;
    }
}

class Thread1Work implements Runnable {
    @Override
    public void run() {
        try {
            System.out.println("second line..:" + ThreadDemo1.met2());
        } catch (Exception e) {}
    }
}

class Thread2Work implements Runnable {
    @Override
    public void run() {
        System.out.println("third line....");
    }
}




