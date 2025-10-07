package day07aug;


public class ClassDemo4 {
	public static void main(String[] args) {
//		new LifeCycle();
		LifeCycle.newInstance();
		LifeCycle.met();
	}
}
class LifeCycle{
	static int x=10;
	static {
		System.out.println("static block called..."+x);
	}
	public LifeCycle() {
		System.out.println("cons called...");
	}
		
	public static LifeCycle newInstance() {
		System.out.println("static factory method called..");
		return new LifeCycle();
	}
	public static void met() {
		System.out.println("static method called...");
	}
}