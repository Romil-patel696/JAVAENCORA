//package DAY1;
//
//public class Main2{
//	public static void main(String []args) {
//		
//		computer mycomputer=new computerBuilder().setCpu("intel").setStorage("32 gb").build();
//		System.out.println(mycomputer);
//	}
//}
//
//class computer{
//	String cpu;
//	String storage;
//	String ram;
//	
//	public computer(String cpu, String storage, String ram ) {
//		this.ram=ram;
//		this.storage=storage;
//		this.cpu=cpu;
//	}
//	@Override
//	public String toString() {
//		return "computer CPU: "+cpu +"ram : "+ram+"storage :"+storage;
//	}
//	
//}
//
//
//class computerBuilder{
//	String cpu;
//	String storage;
//	String ram;
//	
//	public computerBuilder setCpu(String cpu) {
//		this.cpu=cpu;
//		return this;
//	}
//	public computerBuilder setRam(String ram) {
//		this.ram=ram;
//		return this;
//	}
//	public computerBuilder setStorage(String storage) {
//		this.storage=storage;
//		return this;
//	}
//	
//	public computer build() {
//		return  new computer(cpu, storage, ram);
//	}
//}
