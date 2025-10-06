package assignments4;

public class TransposeArr {
	
	public static void main(String []args) {
		int[][] arr  = new int[][] {{1,2,3},{4,5,6},{7,8,9}};
		
		TransposeArr sai = new TransposeArr();
		PrintArr.Print(arr);
		int[][] arrt = sai.trans(arr);
		PrintArr.Print(arrt);
		
	}
	
	public int[][] trans(int[][] arr) {
		
		int[][] temp = new int[arr.length][arr[0].length];
		for(int i = 0; i < arr.length; i++) {
			for(int j = 0; j < arr[0].length; j++) {
				temp[i][j] = arr[j][i];
			}
		}
		
		return temp;
	}
	
	
	
	
	
}
