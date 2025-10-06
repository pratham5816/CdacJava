package ques43;



public class Circle extends Processor{
	
	public Circle(int member) {
		super(member);
		
	}

	@Override
	public void process() {
		System.out.println("The Area of Circle is: " + (this.member*this.member));	
		
	}
	

		

}
