package assignments4;

public class Median {
	
	public static void main(String []args){
		
		int[] arr = new int[] {1,2,3,4,5,6,7};
		
		System.out.println(m(arr));
	}
	
	public static int m(int[] arr) {
		int m = arr.length / 2;
		
		return arr[m];
	}
}
