package session6;

public class TraHello implements HelloWorldInter {
	
	@Override
	public void sayHello() {
		System.out.println("Hello World");
	}
	
	
	
	public static void main(String[] args) {
		HelloWorldInter x = new TraHello();
		x.sayHello();
	}
}
