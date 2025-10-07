package day07aug;

public class TemplatingDemoInter {
	public static void main(String[] args) {
		DominosInter dominos=new ShobaDominosInter();
		dominos.sellPizza();
	}
}

interface DominosInter{
	public abstract void delivery();
	public abstract void collectMoney();
	private void makeDough() {
		System.out.println("make dough with secrecy...by dominos");
	}
	private void addIngredients() {
		System.out.println("add ingredients with secrecy by dominos");
	}
	private void bakePizza() {
		System.out.println("bake pizza with secrecy by dominos..");
	}
	private void makePizza() {//template methods...
		makeDough();
		addIngredients();
		bakePizza();
	}
	public default void sellPizza() {//template methods...
		collectMoney();
		makePizza();
		delivery();
	}
}
class ShobaDominosInter implements DominosInter{
	@Override
	public void collectMoney() {
		System.out.println("Collect money as per indian standard..");
	}
	@Override
	public void delivery() {
		System.out.println("deliver pizza in bike....");
	}
}