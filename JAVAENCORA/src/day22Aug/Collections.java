package day22Aug;
import java.util.*;

public class Collections {
  public static void main(String []args) {
	  // iterables (interface)  -> implemented by collection(interface) ->List 
	  
	  List<Integer> Col1=new ArrayList<>();
	  Scanner sc=new Scanner(System.in);
	  System.out.println("enter the no. of  value you want to enter ");
	  int a=sc.nextInt();
	  for(int i=0; i<a; i++) {
		  System.out.print("Enter teh value "+ (i+1));
		  Col1.add(sc.nextInt());
	  }
	  for(Integer i : Col1) {
		  System.out.print(i+ "  ");
	  }
	  
	  System.out.println("value at third idx  "+Col1.get(3));
	  Col1.set(2, 999);
	  for(Integer i : Col1) {
		  System.out.print("  " +i);
	  }
	  
	  Col1.remove(3);
	  for(Integer i : Col1) {
		  System.out.print("  " +i);
	  }
	  
	  System.out.println(Col1.size());
	  System.out.println(Col1.isEmpty());
	  
	  Col1.clear();
	  System.out.println(Col1.isEmpty());
	  
	  
	  
//	  
//	  List<Integer> Col1=new ArrayList<>();
//	  Scanner sc=new Scanner(System.in);
//	  System.out.println("enter the no. of  value you want to enter ");
//	  int a=sc.nextInt();
//	  for(int i=0; i<a; i++) {
//		  System.out.print("Enter teh value "+ (i+1));
//		  Col1.add(sc.nextInt());
//	  }
//	  for(Integer i : Col1) {
//		  System.out.println(i);
//	  }
//	  
	  
	  
  }
}
