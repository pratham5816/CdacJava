package assignments3;

public class MathOpMul {
	
	public int multiply(int x , int y) {
		return x * y;
	}
	
	public float multiply(float x , float y , float z) {
		return x * y * z;
	}
	
	public int multiply(int[] arr) {
		int s = 1;
		
		for(int i : arr) {
			s *= i;
		}
		return s;
	}
	
	public double multiply(double x , int y) {
		return x * y;
	}
	
	
	public static void main(String args[]) {
		int[] arr = new int[] {1,2,3,4,5,};
		
		MathOpMul m = new MathOpMul();
		
		System.out.println(m.multiply(arr));
	}
	
}
