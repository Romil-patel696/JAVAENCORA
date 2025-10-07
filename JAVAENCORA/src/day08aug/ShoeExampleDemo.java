package day08aug;

public class ShoeExampleDemo {
	public static void main(String[] args) {
		ShoeFactoryy factory=new BataShoeFactory();
		ShoeShopp shop=new KakaShoeShop();
		//dependency injection
		shop.setFactory(factory);
		
		Shoe shoe=shop.sellShoe();
		
		System.out.println(shoe);
		
	}
}
abstract class Shoe{
	
}
class LeatherShoe extends Shoe{
	@Override
	public String toString() {
		return "This is leather shoe...";
	}
}
class SportsShoe extends Shoe{
	@Override
	public String toString() {
		return "This is sports Shoe....";
	}
}
interface Manufacturer{
	public Shoe makeShoe();
}
abstract class ShoeFactoryy implements Manufacturer{}
class BataShoeFactory extends ShoeFactoryy{
	@Override
	public Shoe makeShoe() {
		// TODO Auto-generated method stub
		return new LeatherShoe();
	}
}
class LakhaniShoeFactory extends ShoeFactoryy{
	@Override
	public Shoe makeShoe() {
		return new SportsShoe();
	}
}
interface Seller{
	public Shoe sellShoe();
}
abstract class ShoeShopp implements Seller{
	private ShoeFactoryy factory;
	public void setFactory(ShoeFactoryy factory) {
		this.factory=factory;
	}
	public ShoeFactoryy getFactory() {
		return this.factory;
	}
}
class KakaShoeShop extends ShoeShopp{
	@Override
	public Shoe sellShoe() {
		// TODO Auto-generated method stub
		return getFactory().makeShoe();
	}
}
