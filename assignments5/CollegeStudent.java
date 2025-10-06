package assignments5;

public class CollegeStudent extends Student{
	protected int semester;
	

	public CollegeStudent() {
		this.rollNo = -1;
		this.percentage = -1;
		this.semester = -1;
	}
	
	public CollegeStudent(int rollNo , int percentage , int semester) {
		this.rollNo = rollNo;
		this.percentage = percentage;
		this.semester = semester;
	}
	
	@Override
	public void show() {
		System.out.println("RollNo: " + this.rollNo + " Percentage: " + this.percentage + " Semester: " + this.semester);
	}
	
	
	
}
