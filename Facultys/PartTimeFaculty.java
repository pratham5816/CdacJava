package Facultys;

public class PartTimeFaculty extends Faculty {
	protected int hour;
	protected int rate;
	
	public PartTimeFaculty() {
		
	}
	
	public void input_PTF(int facultyid , int salary, int hour , int rate) {
		this.facultyid = facultyid ;
		this.hour = hour;
		this.rate = rate;
		this.salary = hour * rate;

	}
	
	
	public void display() {
		System.out.println("Hour: " + hour + " Rate: " + rate + " Salary: " + salary + "Rs FacultyId: " + facultyid);
	}
	
	
}
