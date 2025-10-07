package day07aug;

public class AbstractDemo {
	public static void main(String[] args) {
		MyAbstract obj=new MyAbstractSub();
		
	}
}
abstract class MyAbstract{
	public MyAbstract() {
		System.out.println("abs cons called...");
	}
	public abstract void met();
	public void meet() {
		System.out.println("meet non abs called...");
	}
}
abstract class Abc{}
class MyAbstractSub extends MyAbstract{
	public MyAbstractSub() {
		System.out.println("sub class cons called....");
	}
@Override
	public void met() {
		// TODO Auto-generated method stub
		
	}	
}

