package exception;

public class ExceptionDemo2 {
	public static void main(String[] args) {
		System.out.println("before exception....");
		if(args.length==0) {
			System.out.println("Please enter a command line argument...");
		}
		else {
			String a=args[0];
			if(Character.isDigit(a.charAt(0))) {
				int x=Integer.parseInt(args[0]);
				if(x==0) {
					System.out.println("Please enter a non zero value...");
				}
				else {
					int i=1/x;
				}
			}
			else {
				System.out.println("please enter a number value...");
			}
		}
		System.out.println("after exception...");
	}
}
