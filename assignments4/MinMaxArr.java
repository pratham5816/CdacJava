package assignments4;

public class MinMaxArr {
	
	public static void main(String args[]) {
		int[] arr = new int[] {1,2,3,4,5,6,7,8,9,0};
		MinMaxArr x = new MinMaxArr();
		System.out.println(x.max(arr));
		System.out.println(x.min(arr));
		
		
	}
	
	
	public int max(int[] arr) {
		int m = Integer.MIN_VALUE;
		
		for(int i : arr) {
			if(i > m) {
				m = i;
			}
		}
		
		return m;
	}
	
	public int min(int[] arr) {
		int m = Integer.MAX_VALUE;
		
		for(int i : arr) {
			if(m < i) {
				m = i;
			}
		}
		
		return m;
	}
}
