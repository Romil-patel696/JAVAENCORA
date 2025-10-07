package exception;

	public class ExceptionDemo {
		public static void main(String[] args) {
			System.out.println("before exception....");
			try {
				int i=1/Integer.parseInt(args[0]);
			}catch(ArithmeticException e) {
				
			}catch(ArrayIndexOutOfBoundsException ae) {
				
			}catch(NumberFormatException ne) {
				
			}catch(Exception ee) {
				
			}
			System.out.println("after exception...");
		}
	}


