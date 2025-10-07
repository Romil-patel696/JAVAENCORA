package day18aug;

//jdk8 - 2014 - Lambda introduced
public class LamdaDemo {
	public LamdaDemo() {
		System.out.println("cons called....");
	}
	public static void main(String[] args) {
		//LAMBDA
		MyInter mi=()->{
			System.out.println("met called....");
			return "aa";
		};
		
		MyInter2 mi2=(x,y)->{return x+":"+y;};
		
		MyInter4 mi4=(a, b)->{
//			String ann;
//			if(a>b) {
//				ann="asce";
//			}
//			else {
//				ann="desc";
//			}
			System.out.println("4th interface ");
			return a>b?"asce":"desc";
		};
		
		System.out.println(mi2.met("encora",100));
		mi.met();
		myMet(mi);
		
		
		
		//4th interface
		System.out.println(mi4.doThis(4, 5));
		
		
		
		//METHOD REFERENCING, pre defined method can be used in lambda , here add method will be defined fro lambda 
		mi=LamdaDemo::add;// LamdaDemo is teh class, and add is a method which we are using for lambda rather being writing the whole definition we are refering to a metgod ...and because we are [ LamdaDemo::methodName;]  LamdaDemo is class so the constructor of teh class wil be called  :: method referencing.. . below more like teh same is done  
		mi.met();
		
		mi=new LamdaDemo()::add2;
		mi.met();
		
		MyInter3 mi3=LamdaDemo::new;
		mi3.met();
		
	}
	public static String add() {
		System.out.println("add method logic called...");
		return "1";
	}
	public  String add2() {
		System.out.println("add 2222 method logic called...");
		return "1";
	}
	public static void myMet(MyInter mi) {
		mi.met();
	}
	
}
//rule - lambda works only with interfaces
//and the interface should have only one abstract method - FUNCTIONAL INTERFACE
@FunctionalInterface
interface MyInter{
	//change the data type need to changne in the use 
	//abstract method=> no {} or definetion.
    public String met();
//	public void meat();
	public default void meet() {}
	private void meeeeeet() {}
}
interface MyInter2{
	public String met(String s,int i);
}
interface MyInter3{
	public void met();
}
interface MyInter4{
	public String doThis(int a, int b);
}
//