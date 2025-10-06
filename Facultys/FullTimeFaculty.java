package Facultys;

public class FullTimeFaculty extends Faculty{
	
	protected int basic;
	protected int allowance;
	
	public void input_FTF(int facultyid , int salary, int basic , int allowance) {
		this.basic = basic;
		this.allowance = allowance;
		this.facultyid = facultyid;
		this.salary = basic + allowance;
	}
	
	
	public void display() {
		System.out.println("basic: " + basic + " allowance: " + allowance + " Salary: " + salary + "Rs FacultyId: " + facultyid);
	}
	
	
}
