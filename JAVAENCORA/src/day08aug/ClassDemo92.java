//package day08aug;
//interface FactoryChoice{
//	public final static int bataShoeFactory=1;
//	public final static int lakhaniShoeFactory=2;
//}
//interface ShoeChoice{
//	public final static int leatherShoe=1;
//	public final static int sportsShoe=2;
//}
//public class ClassDemo92 {
//	public static void main(String[] args) {
//		ShoeExample se=new ShoeExample();
//		se.sellShoe(FactoryChoice.lakhaniShoeFactory,ShoeChoice.sportsShoe);
//	}
//}
//class ShoeExample{
//	public void sellShoe(int choice,int shoechoice) {
//			Shoe shoe=makeShoe(choice,shoechoice);
//			System.out.println(shoe);
//		
//	}
//	public Shoe makeShoe(int choice,int shoechoice) {
//		
//		if(choice==1) {
//			return bataFactoryMakeShoe(shoechoice);
//		}
//		else if(choice==2) {
//			return lakhaniFactoryMakeShoe(shoechoice);
//		}
//		else {
//			return null;
//		}
//	}
//	
//	public Shoe bataFactoryMakeShoe(int choice) {
//		if(choice==1) {
//			return new LeatherShoe("bata");
//		}
//		else if(choice==2) {
//			return new SportsShoe("bata");
//		}
//		else {
//			return null;
//		}
//	}
//	public Shoe lakhaniFactoryMakeShoe(int choice) {
//		if(choice==1) {
//			return new LeatherShoe("lakhani");
//		}
//		else if(choice==2) {
//			return new SportsShoe("lakhani");
//		}
//		else {
//			return null;
//		}
//	}
//	class Shoe{}
//	class LeatherShoe extends Shoe{
//			String company;
//			public LeatherShoe(String company) {
//				this.company=company;
//			}
//			@Override
//			public String toString() {
//				return "Leather Shoe...From:"+company;
//			}
//		
//	}
//	class SportsShoe extends Shoe{
//		String company;
//		public SportsShoe(String company) {
//			this.company=company;
//		}
//		@Override
//		public String toString() {
//			return "Sport Shoe...From:"+company;
//		}
//	}
//}interface FactoryChoice{
//	public final static int bataShoeFactory=1;
//	public final static int lakhaniShoeFactory=2;
//}
//interface ShoeChoice{
//	public final static int leatherShoe=1;
//	public final static int sportsShoe=2;
//}
//public class ClassDemo92 {
//	public static void main(String[] args) {
//		ShoeExample se=new ShoeExample();
//		se.sellShoe(FactoryChoice.lakhaniShoeFactory,ShoeChoice.sportsShoe);
//	}
//}
//class ShoeExample{
//	public void sellShoe(int choice,int shoechoice) {
//			Shoe shoe=makeShoe(choice,shoechoice);
//			System.out.println(shoe);
//		
//	}
//	public Shoe makeShoe(int choice,int shoechoice) {
//		
//		if(choice==1) {
//			return bataFactoryMakeShoe(shoechoice);
//		}
//		else if(choice==2) {
//			return lakhaniFactoryMakeShoe(shoechoice);
//		}
//		else {
//			return null;
//		}
//	}
//	
//	public Shoe bataFactoryMakeShoe(int choice) {
//		if(choice==1) {
//			return new LeatherShoe("bata");
//		}
//		else if(choice==2) {
//			return new SportsShoe("bata");
//		}
//		else {
//			return null;
//		}
//	}
//	public Shoe lakhaniFactoryMakeShoe(int choice) {
//		if(choice==1) {
//			return new LeatherShoe("lakhani");
//		}
//		else if(choice==2) {
//			return new SportsShoe("lakhani");
//		}
//		else {
//			return null;
//		}
//	}
//	class Shoe{}
//	class LeatherShoe extends Shoe{
//			String company;
//			public LeatherShoe(String company) {
//				this.company=company;
//			}
//			@Override
//			public String toString() {
//				return "Leather Shoe...From:"+company;
//			}
//		
//	}
//	class SportsShoe extends Shoe{
//		String company;
//		public SportsShoe(String company) {
//			this.company=company;
//		}
//		@Override
//		public String toString() {
//			return "Sport Shoe...From:"+company;
//		}
//	}
//}