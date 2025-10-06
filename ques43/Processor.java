package ques43;

import java.util.*;

public abstract class Processor{
	int member;
	
	public Processor(int member) {
		this.member = member;
	}
	
	public abstract void process();
	
	
	public void display() {
		System.out.println("Value of member: " + member);
	}
	
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Your Choice Factorial or Area of circle" );
		System.out.println("Type -> FACTORIAL || CIRCLE : ");
		String s = sc.next();
		s = s.strip().toLowerCase();
		
		
		System.out.println("Enter Number(Member): ");
		
		int temp = sc.nextInt();
	
		
		if(s.equals("factorial")) {
			Processor p = new Factorial(temp);
			p.process();
		}else if(s.equals("circle")) {
			Processor p = new Circle(temp);
			p.process();
			
		}else {
			System.out.println("INVALID CHOICE");
		}
		
		
		sc.close();

	
	
	
	}
}
