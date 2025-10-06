package assignments3;

import java.util.*;

public class MathOp {
	int x , y , res;
	
	
	public void init() {
		Scanner sc = new Scanner(System.in);
		
		
		System.out.print("Enter X: " );
		
		x = sc.nextInt();
		
		System.out.println();
		
		System.out.print("Enter Y: " );
		
		y = sc.nextInt();
		
		sc.close();
		
	}
	
	public void add() {
		res = x + y;
	}
	
	public void multiply() {
		res = x * y;
	}
	
	public void power() {
		res = (int) Math.pow(x,y);
	}
	
	public void display() {
		System.out.println("Result : " +this.res);
	}
	
	public static void main(String args[]) {
		MathOp m = new MathOp();
		m.init();
		m.power();
		m.display();
		
		
	}
	
}
