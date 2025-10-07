package DAY1;

public class MAinDeco {
public static void main(String []args) {
	Thali newThali=new Rice(new Dal());
	System.out.println(newThali.cost());
	Thali newThali2=new Rice(new Dal(new Chicken()));
	System.out.println(newThali2.cost());
}

}
abstract class Thali{
	public abstract int cost();
}

abstract class  vegThali extends Thali{
	
}
abstract class  NonVegThali extends Thali{
	
}

class Rice extends vegThali{
	Thali thali;
public Rice() {
		
	}
	public  Rice(Thali thali) {
		this.thali=thali;
		
	}
	@Override
	public int cost() {
		if(thali!=null) {
			return 10+thali.cost();
		}
		return 10;
	}
}
class Dal extends vegThali{
	Thali thali;
	public Dal() {
		
	}
	public  Dal(Thali thali) {
		this.thali=thali;
		
	}
	@Override
	public int cost() {
		if(thali!=null) {
			return 20+thali.cost();
		}
		return 20;
	}
}


class Chicken extends NonVegThali {
	Thali thali;
	public Chicken() {
		
	}
	public  Chicken(Thali thali) {
		this.thali=thali;
		
	}
	@Override
	public int cost() {
		if(thali!=null) {
			return 50+thali.cost();
		}
		return 50;
	}
}