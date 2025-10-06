package assignments4;

public class PrintArr {
	
	
	public static void Print(int[] arr) {
		
		for(int i : arr) {
			System.out.print(i + " ");
		}
		
		System.out.println();
		
	}
	
	public static void Print(int[][] arr) {
		
		for(int i[] : arr) {
			for(int j : i) {
			System.out.print(j + " ");
			}
			System.out.println();
		}
		
		System.out.println();
		
	}
}
