package day13Aug;

public class EnumDemo {
	public static void main(String[] args) throws Exception{
		Fruits fruits=Fruits.Apple;
		System.out.println(fruits);
		
		//met(fruits);
		
		if(fruits.equals(Fruits.Apple)) {
			System.out.println("its apple...");
		}
		switch(Fruits.Apple) {
		case Apple:{
			System.out.println("its apple....");
		}
		}
		met(Fruits.Apple);
	}
	
	static void met(Fruits f) {
		System.out.println(f);
		System.out.println(f.getPrice());
	}
}
enum Fruits{
	Apple(10),Mangoe(30),Banana(20);
	int price;
	private Fruits(int p) {
		this.price=p;
	}
	public int getPrice() {
		return this.price;
	}
}