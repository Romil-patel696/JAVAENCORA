package day07aug;


public class ClassDemo3{
	public static void main(String[] args)throws Exception {
		new ShoeFactory();//static
		Class.forName("day07aug.ShoeFactory").getConstructor(String.class).newInstance("blabla");//dynamic
		
		Class.forName("day07aug.ShoeFactory").getConstructor(String.class,int.class).newInstance("blabla",20);//dynamic
	}
	
}
class ShoeFactory{
	public ShoeFactory() {
		System.out.println("default cons called...");
	}
	public ShoeFactory(String name) {
		System.out.println("string cons called..."+name);
	}
	public ShoeFactory(String name,int age) {
		System.out.println("string-int cons called..."+name+":"+age);
	}
}
class ShoeShop{}

