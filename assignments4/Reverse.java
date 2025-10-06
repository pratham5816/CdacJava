package assignments4;

public class Reverse {

	public static void main(String args[]) {
		
		int[] arr = new int[] {1,2,1,2,8,4,7,7,5,6,6,7,8,9,0};
		Reverse x = new Reverse();
		
		x.printArr(arr);
		
		x.rev(arr);
		
		x.printArr(arr);
		
		
		
		
	}
	
	public void printArr(int[] arr) {
		for(int i: arr) {
			System.out.print(i + " ");
		}
		System.out.println();
	}
	
	public void rev(int[] arr) {
		int i = 0; 
		int j = arr.length - 1;
		
		while(i < j) {
			int temp = arr[i];
			arr[i] = arr[j];
			arr[j] = temp;
			i++;
			j--;
		}
	}
	
}
