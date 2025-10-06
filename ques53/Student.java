package ques53;
import java.util.*;
public class Student implements StudentFee{
	protected int fee;
	protected String name;
	
	public static void main(String[] args) throws InvalidFeeException{
		Student s = new Student();
		s.getFee();
	}	
	
	public void getFee() throws InvalidFeeException{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Student Name: ");
		String s = sc.next();
		name = s;           
		System.out.println("Enter fee: ");
		int f = sc.nextInt();
		this.fee = f;
		if(fee < 0) {
			sc.close();
			throw new InvalidFeeException("Fee cant be zero. (user definded exception)");
			
		}else {
			System.out.println("User Student Accepted!");
			sc.close();
		}
		
		
		
	}
}
