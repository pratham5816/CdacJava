package session6;

public class Student extends Object implements Cloneable{
	
	private int rollNo;
	private String name;
	Course c;
	
	public Student(int r , String name , Course c) {
		super();
		this.rollNo = r;
		this.name  = name;
		this.c = c;
	}
	
	public String toString() {
		return "Roll " + this.rollNo + " Name " + this.name;
	}
	
	
//	public Object Clone() throws CloneNotSupportedException{
//		return;
//	}

}
