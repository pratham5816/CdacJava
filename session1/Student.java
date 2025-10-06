package session1;
import java.util.*;

public class Student {
	private int rollno;
	private String name;
	private static String collegeName;
	
	static {
		collegeName = "INFOWAY";
	}
	
	
	public Student(int r , String n){
		this.rollno = r;
		this.name = n;
	}
	
	
	public String toString() {
		return "Name : " + this.name + " Rollno : " + this.rollno + " College Name : " + Student.collegeName;
	}
	
	public static void main(String args[]) {
		Student s1 = new Student(60,"PRATHAM");
		System.out.println(s1);
	}
}
