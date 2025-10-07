package day13Aug;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Field;

public class AnnoDemo2 {
	public static void main(String[] args)throws Exception {
		Bhai salmanbhai=new Bhai();
		salmanbhai.buyRakhee(new Dukaandaar());
	}
}
class Bhai{
	public void buyRakhee(Dukaandaar nukkadshop)throws Exception {
		Rakhee rakhee=nukkadshop.sellRakhee();
		System.out.println(rakhee);
	}
}
class Dukaandaar{
	public Rakhee sellRakhee()throws Exception {
		Rakhee rakhee=new Rakhee();
		Class c=rakhee.getClass();
		Field f=c.getDeclaredField("diamonds");
		f.setAccessible(true);
		Inject inject=(Inject)f.getAnnotation(Inject.class);
		if(inject!=null) {
			String value=inject.moneyValue();
			rakhee.diamonds="diamonds set with value..:"+value;
		}
		f=c.getDeclaredField("gold");
		f.setAccessible(true);
		inject=(Inject)f.getAnnotation(Inject.class);
		if(inject!=null) {
			String value=inject.moneyValue();
			rakhee.gold="gold set with value..:"+value;
		}
		f=c.getDeclaredField("moti");
		f.setAccessible(true);
		inject=(Inject)f.getAnnotation(Inject.class);
		if(inject!=null) {
			String value=inject.moneyValue();
			rakhee.moti="moti set with value..:"+value;
		}
		return rakhee;
	}
}
@Retention(RetentionPolicy.RUNTIME)
@interface Inject{
	String moneyValue();
}
class Rakhee{
	@Inject(moneyValue="million dollor")
	String diamonds;
	
	String moti;
	
	@Inject(moneyValue="2 million")
	String gold;
	public String toString() {
		return diamonds+":"+moti+":"+gold;
	}
}