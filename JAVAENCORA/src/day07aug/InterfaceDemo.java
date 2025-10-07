package day07aug;

public class InterfaceDemo {
	public static void main(String[] args) {
		System.out.println(MyInter.pi);
	}
}
interface MyInter{
	public final static float pi=3.14f;//constant literals
	public void met();
	private void meet() {
		
	}
	public default void meeeeet() {
		
	}
}
interface MyInter2 extends MyInter{
	
}
interface MyInter3{
	
}
class MyInterImpl implements MyInter2,MyInter3{
	@Override
	public void met() {
		// TODO Auto-generated method stub
		
	}
}