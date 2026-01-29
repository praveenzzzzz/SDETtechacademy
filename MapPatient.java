package Collections;
 
import java.util.*;
public class MapPatient{
public static void main(String[] args)
{
TreeMap<Integer, String>Patient=new TreeMap<>();
Patient.put(101, " praveen ");
Patient.put(102, " kumar ");
Patient.put(103, " st ");

		
System.out.println("Added Patient:" + Patient);

Patient.put(104,"balaji updated");
System.out.println("updated Patient:" + Patient);
System.out.println("patient id 102: "+ Patient.get(102));

Patient.remove(101);
System.out.println("after removal:" +Patient );

if(Patient.containsKey(106)) {
	System.out.println(" patient exists");
}
else
{
	System.out.println("patient does not exist");
}

	System.out.println("total patients:" + Patient.size());
	
	Patient.clear();
	System.out.println("system cleared" + Patient);
 
}
}
 