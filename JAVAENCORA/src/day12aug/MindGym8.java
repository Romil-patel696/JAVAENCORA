package day12aug;

public class MindGym8 {
	public static void main(String[] args) throws Exception{
		//First Scenario - multiton - more memory
		Sheep obj1=new Sheep();
		Sheep obj2=new Sheep();
		obj1.name="sheep1";obj2.name="sheep2";
		System.out.println(obj1+":"+obj2);
		System.out.println(obj1.name+":"+obj2.name);
		
		//second scenario - singleton - data not safe
//		Sheep sobj1=new Sheep();
//		Sheep sobj2=sobj1;
//		sobj1.name="sheep 1111."; sobj2.name="sheep 222..";
//		System.out.println(sobj1.name+":"+sobj2.name);
		
		//third scenario - prototype - memory and data both are safe
//		Sheep mothersheep=new Sheep();
//		Sheep dolly=mothersheep.getClone();
//		mothersheep.name="iam the mother...";
//		dolly.name="iam the clone dolly..";
//		System.out.println(mothersheep.name+":"+dolly.name);
//		
	}
}
class Sheep implements Cloneable{
	public Sheep() {
		System.out.println("sheep cons called...");
	}
	String name;
	
	public Sheep getClone() throws Exception{
		return (Sheep)super.clone();
	}
}