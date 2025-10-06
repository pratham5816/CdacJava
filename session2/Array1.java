package session2;
import java.util.*;

public class Array1 {
	
	
	public static void main(String[] agrs) {
		
//		int arr[]  = new int[5];
//		
//		int []arr1 = new int[] {1,2,4,6,7,8};
//		
//		int[] arr2 = {1,23,4,5,6};
		
		Array1 a = new Array1();
		
		int[] arr3 = a.createArr();
		
		a.printarr(arr3);
		
		
	}
	
	public int[] createArr(){
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter size of arr : ");
		
		int size = sc.nextInt();
		int[] newarr = new int[size];
		for(int i = 0; i < size; i++) {
			System.out.println("Element: " + (i+1));
			newarr[i] = sc.nextInt();
		}
		sc.close();
		return newarr;
		
	}
	
	public void printarr(int[] arr) {
		for(int i : arr) {
			System.out.print(i + " ");
		}
	}
}



