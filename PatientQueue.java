package Collections;
import java.util.LinkedList;

public class PatientQueue {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
LinkedList<String>patients=new LinkedList();

patients.add("praveen");
patients.add(" kumar");
patients.add(" st");

System.out.println("Patient List:" + patients);
System.out.println("First Patient :" + patients.getFirst());
System.out.println("Treated Patient:" + patients.getFirst());
System.out.println("next Patient :" + patients.getFirst());
System.out.println("Total Remaining Patients: " + patients.size());


	}

}
