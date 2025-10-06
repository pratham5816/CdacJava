package assignments4;

public class EvenOdd {
	
	public static void main(String... args) {
		
		int[][] arr = new int[][] {{1,2,3},{4,5,6},{7,8,9}};
		
		print(arr);
		
		
		
	}
	
	public static void print(int[][] arr) {
		int[] odd = new int[arr.length * arr[0].length];
		int e = 0;
		int o = 0;
		int[] even = new int[arr.length * arr[0].length];

		for(int i = 0; i < arr.length; i++) {
			for(int j = 0; j < arr[i].length; j++) {
				if(arr[i][j] % 2 == 0) {
					even[e] = arr[i][j];
					e++;
				}else {
					odd[o] = arr[i][j];
					o++;
				}
			}
		}
		
		
		System.out.print("odd :");
		for(int i : odd) {
			if(i != 0)
			System.out.print(i + " ");
		}
		System.out.print("even :");
		for(int j : even) {
			if(j != 0)
			System.out.print(j + " ");
		}
	}
}
