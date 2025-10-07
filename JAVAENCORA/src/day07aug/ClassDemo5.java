package day07aug;


public class ClassDemo5 {
	public static void main(String[] args) {
		Paint p=new RedPaint();
		System.out.println(p.x);
		System.out.println(Paint.x);
		System.out.println(RedPaint.x);
		p.met();
		p.met2();
	}
}
abstract class Paint{
	static int x=10;//variables dont have overriding
	final public void met() {
		System.out.println("paint method...");
	}
	public abstract void met2();
}
class RedPaint extends Paint{
	static int x=20;
	public void met2() {
		System.out.println("red paint method...");
	}
}