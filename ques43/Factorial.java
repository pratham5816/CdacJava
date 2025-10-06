package ques43;


public class Factorial extends Processor{
	
	public Factorial(int member) {
		super(member);

	}
	
//
//	public void process(int number){
//		
//	}

	@Override
	public void process() {
		int f = 1;
		for(int i = 1; i <= member; i++) {
			f *= i;
		}
		System.out.println("The Factorial of " + member  + " is " + f);
		
	}
}
