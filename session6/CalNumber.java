package session6;

public class CalNumber extends Factorial implements Compare , StaticCal{

	public int add(int a , int b) {
		return a + b;
	}
	@Override
	public int min(int a , int b) {
		return Math.min(a, b);
	}
	@Override
	public int sub(int a, int b) {
		return Math.abs(a-b);
	}
	@Override
	public int avg(int a , int b) {
		return  (a+b)/2;
	}
	
	
}
