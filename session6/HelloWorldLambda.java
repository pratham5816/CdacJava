package session6;

public class HelloWorldLambda {
	public static void main(String[] args) {
		HelloWorldInter s = () -> System.out.println("HELLO");
		
		
		s.sayHello();
	}
}
