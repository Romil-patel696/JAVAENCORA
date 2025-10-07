//package day22Aug;
//
//
//import java.util.Collections;
//import java.util.HashSet;
//import java.util.Objects;
//import java.util.Optional;
//import java.util.Set;
//import java.util.TreeSet;
//
//public class ColDemo4 {
//	public static void main(String[] args) {
//		//Set<Employees> myset=new HashSet<Employees>();
//		Set<Employees> myset=new TreeSet<Employees>();
//		myset.add(new Employees("ramu",20));
//		myset.add(new Employees("ramu",20));
//		
//		System.out.println(myset);
//		
//		
//	}
//}
//class Employees implements Comparable<Employees>{
//	String name;
//	int age;
//	public Employees(String name,int age) {
//		this.name=name;this.age=age;
//	}
//	@Override
//	public int compareTo(Employees o) {
//		int result=this.name.compareTo(o.name);
//		if(result==0) {
//			return this.age-o.age;
//		}
//		else {
//			return result;
//		}
//		
//		int res2=this.name.compareTo(o.name);
//		Optional.ofNullable(o)
//		.filter((obj)->res2!=0)
//		//.map((n)-> this.age-o.age)
//		.orElseGet(()->{return this.age-o.age;});
//		
//		return res2;
//	}
//	@Override
//	public String toString() {
//		return this.name+":"+this.age;
//	}
//	@Override
//	public int hashCode() {
//		return Objects.hash(age, name);
//	}
//	@Override
//	public boolean equals(Object obj) {
//		if (this == obj)
//			return true;
//		if (obj == null)
//			return false;
//		if (getClass() != obj.getClass())
//			return false;
//		Employees other = (Employees) obj;
//		return age == other.age && Objects.equals(name, other.name);
//	}
//	
//}