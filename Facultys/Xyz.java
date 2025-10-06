package Facultys;

public class Xyz {
	public static void main(String[] args) {
		PartTimeFaculty siya = new PartTimeFaculty();
		PartTimeFaculty jiya = new PartTimeFaculty();
		FullTimeFaculty eiya = new FullTimeFaculty();
		FullTimeFaculty wiya = new FullTimeFaculty();
		
		siya.input_PTF(1 , 3000, 3, 400);
		jiya.input_PTF(2, 4500 , 4 , 220);
		eiya.input_FTF(01, 2220, 1,  575);
		wiya.input_FTF(02 , 4500 , 4, 300);
		
		
		siya.display();
		jiya.display();
		eiya.display();
		wiya.display();
		
	}
}
