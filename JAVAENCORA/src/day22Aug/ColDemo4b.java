package day22Aug;

import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.TreeSet;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class ColDemo4b {
	public static void main(String[] args) {
		//Set<Employees> myset=new HashSet<Employees>();
		Set<Employees> myset=new TreeSet<Employees>();
		myset.add(new Employees("ramu",20));
		myset.add(new Employees("ramu",20));
		myset.add(new Employees("amitabh",70));
		myset.add(new Employees("kishore",50));
		myset.add(new Employees("amitabh",20));
		
		System.out.println(myset);
		
		
	}
}
class Employees implements Comparable<Employees>{
	String name;
	int age;
	public Employees(String name,int age) {
		this.name=name;this.age=age;
	}
	@Override
	public int compareTo(Employees o) {
//		int result=this.name.compareTo(o.name);
//		if(result==0) {
//			return this.age-o.age;
//		}
//		else {
//			return result;
//		}
		

		return Optional.of(this.name.compareTo(o.name))
		//return Optional.of(o)
		.filter((n)->n!=0)
		.orElseGet(()->this.age-o.age);
		//.filter(new MyPredicate(this,o))
		//.orElseGet(new MySupplier(this,o));
	}
	class MyPredicate implements Predicate<Employees>{
		Employees e1,e2;
		public MyPredicate(Employees e1,Employees e2) {
			this.e1=e1;
			this.e2=e2;
		}
		@Override
		public boolean test(Employees t) {
			return e1.name.compareTo(e2.name)!=0;
		}
	}
	class MySupplier implements Supplier<Integer>{
	Employees e1,e2;
	public MySupplier(Employees e1,Employees e2) {
		this.e1=e1;
		this.e2=e2;
	}
	@Override
		public Integer get() {
			// TODO Auto-generated method stub
			return e1.age-e2.age;
		}
}
	@Override
	public String toString() {
		return this.name+":"+this.age;
	}
	@Override
	public int hashCode() {
		return Objects.hash(age, name);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Employees other = (Employees) obj;
		return age == other.age && Objects.equals(name, other.name);
	}
	
}