package Praveen;
 
public class MultiThread1  extends Thread
{
public void run()
	{
		System.out.println("Thread is running");
	}
public static void main(String[] args)
{
MultiThread1 t= new MultiThread1();
t.start();
}
}
