package day08aug;

public class ClassDemo93 {
	public static void main(String[] args) {
		Ibaco ibaco=new Ibaco();
		Ibaco.Cream icecream=ibaco.makeIceCream(new Ibaco().new Nuts(), new Ibaco().new Fruits());
		System.out.println(icecream);
	}
}
class Ibaco{
	public Cream makeIceCream(Nuts nuts,Fruits fruits) {
		Cream iceCream=new Cream();
		iceCream.add(nuts,fruits);
		return iceCream;
	}
	
	class Cream{
		Nuts nuts;Fruits fruits;
		public void add(Nuts nuts,Fruits fruits) {
			this.nuts=nuts;
			this.fruits=fruits;
		}
		@Override
		public String toString() {
			return "Cream...:"+nuts+":"+fruits+"Cost is..:"+(this.cost()+nuts.cost()+fruits.cost());
			
		}
		public int cost() {
			return 10;
		}
	}
	class Nuts{
		public int cost() {
			return 10;
		}
		@Override
		public String toString() {
			return "Nuts....";
		}
	}
	class Fruits{
		public int cost() {
			return 5;
		}
		@Override
		public String toString() {
			return "Fruits....";
		}
	}
}