package assignments3;

public class Greatest3 {
	public static void main(String []args) {
		
		int a = 22;
		int b = 33;
		int c = 23;
		
		int[] t = new int[3];
		t[0] = a > b & a > c ? a : 0;
		t[1] = b > a & b > c ? b : 0;
		t[2] = c > a & c > b ? c : 0;
		
		for(int i : t) {
			if(i  != 0) p(i);
		}
		
		System.out.println(a > b ? (a > c ? a : c) : (b > c ? b : c));
	}
	
	
	public static void p(int x) {
		System.out.println("greatest is : " + x);
	}
}
