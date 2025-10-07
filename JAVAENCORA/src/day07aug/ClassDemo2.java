package day07aug;

public class ClassDemo2 {
	public static void main(String[] args) {
		Animal obj=new Animal("aaa");
		System.out.println(obj.name);
		System.out.println(obj);
	}
}
class Animal{
	String name;
	public Animal() {
		System.out.println("Animal default cons called...");
	}
	public Animal(String name) {
		this.name=name;
		System.out.println("string param cons");
	}
	public Animal(String name,int age) {
		System.out.println("two param cons called...");
	}
	
	@Override
	public String toString(){
		return "jsdhjshd";
	}
}


