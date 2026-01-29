package Praveen;

class PatientRegisteration{
	private String id;
	private String name;
	private int age;
	private String illness;
	
	void setALLInfo(String id, String name, int age, String illness) {
		this.id = id;
		this.name = name;
		this.age = age;
		this.illness = illness;
	}
	
	public String getId() {
		return id;
		
	}
	public String getName() {
		return name;
	}
	
	public int getAge() {
		return age;
	}
	
	public String getillness() {
		return illness;
	}
	
};



public class HealthCareSector {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
