package rough;

public class myclass {
	public static void main(String... s) {
		//System.out.println(fac(5));
		
		System.out.println(d(2,5));
	}
	
	
	
	public static int fac(int x) {
		int f = 1;
		for(int i = x; i > 0; i--) {
			f  *=  i;
		}
		return f;
	}
	
	public static double d(int i , int j) {
		
		return ((double)i/j);
	}
}
