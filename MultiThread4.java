package Praveen;
 
public class MultiThread4 {
 
synchronized void withdraw(String Name)
{
System.out.println(Name + " is withdrawing money");
try
{
	Thread.sleep(2000);
}
catch(Exception e){}
 
System.out.println(Name + " Withdrawal completed");
}
	
public static void main(String[] args) {
 
	MultiThread4 atm=new MultiThread4();
	
	new Thread(() -> atm.withdraw("User-1")).start();
	new Thread(() -> atm.withdraw("User-2")).start();
 
	}
 
}
 