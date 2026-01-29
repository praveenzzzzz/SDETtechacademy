package Praveen;

public class MultipleCatchOperation {

	public static void main(String[] args) {
		int a = 10;
		int b = 0;
		
		try {
			System.out.println("sum: " + (a+b));
			System.out.println("division: " + (a/b));
		}
		
		catch (ArithmeticException e) {
			System.out.println("Arithemetic exception occured: not divisible by zero");
		}
		
		catch (Exception e) {
			System.out.println("Generic Exception");
		}
		
		// TODO Auto-generated method stub

	}

}
