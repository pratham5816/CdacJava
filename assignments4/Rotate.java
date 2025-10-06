package assignments4;

public class Rotate {
	
	public static void main(String args[]) {
		
		int[] arr = new int[] {1,2,3,4,5,6,7}; /// index im giving index - 3 ans - // {3,2,1,4,5,6,7}
							// 1,2,7,6,5,4,3, 
		printArr(arr);
		
		rotIndex(arr , 3);
		
		printArr(arr);
		
		
	}                                                    // 1 2 3 4 5 6 7
														//
														//
	
	public static void printArr(int[] arr) {
		for(int i : arr) {
			System.out.print(i + " ");
		}
		System.out.println();
		
	}
	
	public static void rotIndex(int[] arr , int index){
		
		//rev2(arr , 0  , index);
		rev2(arr , index , arr.length-1);
		//rev2(arr , 0 , arr.length-1);
		
		
	}
	
	public static void rev2(int[] arr , int st , int ed) {
			int i = st; 
			int j = ed;
			
			while(i < j) {
				int temp = arr[i];
				arr[i] = arr[j];
				arr[j] = temp;
				i++;
				j--;
			}
		
	}
	
	
}
