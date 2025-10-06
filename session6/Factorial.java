package session6;

public class Factorial {
	public int fac(int x) {
		int f = 1;
		for(int i = x; i > 0; i--) {
			f  *=  i;
		}
		return f;
	}
}
