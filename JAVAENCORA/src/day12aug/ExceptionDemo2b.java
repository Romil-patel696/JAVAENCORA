//package day12aug;
//
//
////throw, throws and finally
//public class ExceptionDemo2b {
//	public static void main(String[] args) {//throws LowBalanceException {
//		Customer customer=new Customer();
//		customer.useATM(new Atm1());
//	}
//}
//
////custom exception
//class Customer{
//	public void useATM(Atm1 atm) {//throws LowBalanceException{
//		System.out.println("before exception....");
//		try{
//			atm.withdraw(5000);
//		}catch(LowBalanceException lb) {
//			lb.printStackTrace();
//		}finally {
//			System.out.println("finally called....");
//		}
//		System.out.println("after exception....");
//	}
//}
//class LowBalanceException extends Exception{
//	String msg;
//	public LowBalanceException(String msg) {
//		this.msg=msg;
//	}
//	@Override
//	public String toString() {
//		return this.msg;
//	}
//}
//
//class Atm1{
//	int balance=1000;
//	public void withdraw(int amount)throws LowBalanceException {
//		if(amount>balance) {
//			
//			throw new LowBalanceException("your balance is low..please refill");
//			
//		}
//	}
//}