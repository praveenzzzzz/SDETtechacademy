package Collections;
 
import java.util.LinkedList;
 
public class PatientManagment {
public static void main(String[] args)
{
LinkedList<String>patients=new LinkedList();
 
patients.add("praveen");
patients.add(" kumar");
patients.add(" st");
 
patients.addFirst("Emergency-Suresh");
patients.addLast("ajith");
 System.out.println("Patient List:" + patients);
 System.out.println("First Patient :" + patients.getFirst());
 System.out.println("First Patient :" + patients.getLast());
 System.out.println("Is Pooja present? " +patients.contains("st"));
 System.out.println("Postion of Deva: " +patients.indexOf("kumar"));
 System.out.println("Treated Patient: " + patients.removeFirst());
patients.remove("ajith");
 System.out.println("Total Remaining Patients: " + patients.size());
 System.out.println("Updated Patient List :");
 
for(String patient : patients)
{
	System.out.println(patient);
 
}
 
 
 
 
 
	
}
 
}
 
 
