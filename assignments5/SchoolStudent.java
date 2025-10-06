package assignments5;

public class SchoolStudent extends Student{
	
	protected int classname;
	
	public SchoolStudent() {
		this.rollNo = -1;
		this.percentage = -1;
		this.classname = -1;
	}
	
	public SchoolStudent(int rollNo , int percentage , int classname) {
		this.rollNo = rollNo;
		this.percentage = percentage;
		this.classname = classname;
	
	}
	
	
	public static void main(String[] args) {
		
	}
}
