package session6;

public class Course implements Cloneable{
	 String c1;
	 String c2;
	 String c3;
	 
	 
	 public Course(String a , String b , String c) {
		 c1 = a;
		 c2 = b;
		 c3 = c;
		 
	 }
	 
	 public String toString(){
		 return c1 +" " +c2 + " "+ c3;
	 }
	 
	 
	 
	
}
