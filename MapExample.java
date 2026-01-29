package Collections;
 
import java.util.*;
import java.util.Map;
 
public class MapExample {
public static void main(String[] args)
{
Map<Integer, String>Employee = new HashMap<>();
//HashMap<Integer, String>Employee1= new HashMap<>();
 
		Employee.put(101, " praveen ");
		Employee.put(102, " kumar ");
		Employee.put(103, " st ");
		Employee.remove(101, "Kumar");
		Employee.size();
		
		System.out.println(Employee);
		System.out.println("contains key 102?" + Employee);
		System.out.println("value at key 104?" + Employee);
		Employee.clear();
		System.out.println("cleared" + Employee);
		
 
	}
 
}
 
 