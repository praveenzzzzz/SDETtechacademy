package Praveen;

public class EmployeeName {

	public static void main(String[] args) {
	String array[]=  {"praveen", "balaji", "diya"};
	for (int i=0; i< array.length; i++) {
		String name = array[i];
		if(name.length() >10) {
			System.out.println("Long Name");
			
		}
		else if (!name.contains(" ")) {
			System.out.println("Single Word Name");
			
			
		}
		else {
			System.out.println("Normal Name");
			
		}
		 System.out.println("UPPER: " +name.toUpperCase());
		 StringBuffer rev= new StringBuffer(name);
		 System.out.println("Reverse: " +rev.reverse());
		 StringBuilder app= new StringBuilder(name);
		 System.out.println("APPENDED: " +app.append("-verified"));
		 
		 
		
	}

	}

}
