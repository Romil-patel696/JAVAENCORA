package day07aug;

public class ComputerShop{
	public static void main(String[] args) {
		ComputerShop.Computer mycomputer=
				new ComputerShop.Computer()
				.setCabinet(new ComputerShop.Cabinet())
				.setRam(new ComputerShop.Ram())
				.build();
		mycomputer.describeComputer();
	}
	static class Computer{
		public Computer() {
			// TODO Auto-generated constructor stub
		}
		CPU cpu;Cabinet cabinet;Ram ram;
		public Computer(CPU cpu,Cabinet cabinet,Ram ram) {
			this.cpu=cpu;this.cabinet=cabinet;this.ram=ram;
		}
		public Computer build() {
			return new Computer(cpu,cabinet,ram);
		}
		public Computer setCabinet(Cabinet cabinet) {
			this.cabinet=cabinet;
			return this;
		}
		public Computer setRam(Ram ram) {
			this.ram=ram;
			return this;
		}
		public Computer setCpu(CPU cpu) {
			this.cpu=cpu;
			return this;
		}
		public void describeComputer() {
			System.out.println(cabinet+":"+cpu+":"+ram);
		}
	}
	
	static class CPU{
		
	}
	static class Cabinet{
		
	}
	static class Ram{
		
	}
}