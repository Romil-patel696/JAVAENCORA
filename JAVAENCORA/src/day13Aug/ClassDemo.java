package day13Aug;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
public class ClassDemo {
	public static void main(String[] args) throws Exception{
		Politician ramu=new Politician();
		PoliceStation p1=new PoliceStation();
		p1.arrest(ramu);
	}
}
class Politician{
	// this class have few public and few private fields and methods .. 
	public String publicName="good man";
	public void publicService(String s, int i) {
		System.out.println(s);
		System.out.println("noble services done.....");
	}
	
	private String secretName="gunda...";
	private void secretService(String s) {
		System.out.println("looting people....");
	}
	
	private int blackMoney=87987978;
//	private String SecretBankDetails()
}
class PoliceStation{
	//use  Object or Politician ..
	public void arrest(Object suspect)throws Exception {
		// using Class api in java we can access everything in to a object by getting its class from which it is declared .,,
		//getting class..
		Class c=suspect.getClass();
		
		Field f=c.getField("publicName");
		// f= public java.lang.String day13Aug.Politician.publicName
		//System.out.println(f);
		System.out.println(f.get(suspect));
		
		
		//for private 
		f=c.getDeclaredField("secretName");
		f.setAccessible(true);
		System.out.println(f.get(suspect));
		
		Method m=c.getMethod("publicService", String.class, int.class);
		m.invoke(suspect, "aa",90);
		
		m=c.getDeclaredMethod("secretService", String.class);
		m.setAccessible(true);
		m.invoke(suspect, "aaa");
		
		
		f=c.getDeclaredField("blackMoney");
		f.setAccessible(true);
		System.out.println(f.get(suspect));
		
		
	}
}



