package assignments5;

public class Student {
	
	protected int rollNo;
	
	protected int percentage;
	
	public Student() {
		this.rollNo = -1;
		this.percentage = -1;
	}
	
	public Student(int rollNo , int percentage) {
		
		this.rollNo = rollNo;
		this.percentage = percentage;
		
	}
	
	public void show() {
		System.out.println("RollNo: " + this.rollNo + " Percentage: " + this.percentage);
	}
	
}	
