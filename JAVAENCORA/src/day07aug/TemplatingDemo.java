package day07aug;

public class TemplatingDemo {
	public static void main(String[] args) {
		Dominos dominos=new ShobaDominos();
		dominos.sellPizza();
	}
}
abstract class Dominos{
	public abstract void delivery();
	public abstract void collectMoney();
	final public void makeDough() {
		System.out.println("make dough with secrecy...by dominos");
	}
	final public void addIngredients() {
		System.out.println("add ingredients with secrecy by dominos");
	}
	final public void bakePizza() {
		System.out.println("bake pizza with secrecy by dominos..");
	}
	final public void makePizza() {//template methods...
		makeDough();
		addIngredients();
		bakePizza();
	}
	final public void sellPizza() {//template methods...
		collectMoney();
		makePizza();
		delivery();
	}
}
class ShobaDominos extends Dominos{
	@Override
	public void collectMoney() {
		System.out.println("Collect money as per indian standard..");
	}
	@Override
	public void delivery() {
		System.out.println("deliver pizza in bike....");
	}
}