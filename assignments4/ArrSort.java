package assignments4;

public class ArrSort {
	public static void main(String args[]) {
		
		int[] arr = new int[] {2,4,1,3, 13 , 232, 4343 , 5353,};
		PrintArr(arr);
		sort(arr);
		PrintArr(arr);
		sortDesc(arr);
		PrintArr(arr);
		
	}
	
	
	public static void sort(int[] arr) {
		
		
		
		for(int i = 0; i < arr.length; i++) {
			for(int j = i + 1; j < arr.length; j++) {
				if(arr[i] > arr[j]) {
					int temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;
				}
			}
		}
		
		
		
	}
	
	public static void sortDesc(int[] arr) {
		
		System.out.println("DESC");

		
		for(int i = 0; i < arr.length; i++) {
			for(int j = i + 1; j < arr.length; j++) {
				if(arr[i] < arr[j]) {
					int temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;
				}
			}
		}
		
		
		
	}
	
	
	public static void PrintArr(int[] arr) {
		
		System.out.println("AS");
		
		for(int i : arr) {
			System.out.print(i + " ");
		}
		
		System.out.println();
		
	}
	
}
