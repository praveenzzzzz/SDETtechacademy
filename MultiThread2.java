package Praveen;
 
public class MultiThread2  extends Thread
{
public void run()
	{
		System.out.println("Thread is running");
	}
public static void main(String[] args)
{
MultiThread2 t= new MultiThread2();
t.start();
}
}
 
 
