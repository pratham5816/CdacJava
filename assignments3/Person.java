package assignments3;

public class Person {
	private int age;
	private String name;
	
	public Person() {
		System.out.println("DEFAULT");
		this.age = 18;
	}
	
	public Person(int a , String n) {
		this.age = a;
		this.name = n;	
	}
	
	public void display() {
		
		System.out.println("Name: " + this.name + "| Age: " + this.age);
	
	}
	
	public static void main(String []args) {
		
		Person p1 = new Person();
		p1.display();
		Person p2 = new Person(33 ,"Pratham");
		p2.display();
	}
	
	
}
