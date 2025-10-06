package session2;

import java.util.*;

public class Array2 {
	
	
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);		
//		int[][] arr = new int[2][3];
//		
//		
//		for(int i = 0; i < arr.length; i++) {
//			for(int j = 0; j < arr[0].length; j++) {
//				System.out.println("Enter element: " + "arr[" + i + "][" + j + "]");
//				arr[i][j] = sc.nextInt();
//			}
//		}
//		
//		Array2 a = new Array2();
//		a.printarr(arr);
		
		Array2 a = new Array2();
//		int[][] arr = a.create2dArr();
//		
//		a.printarr(arr);
		
		
		
		int jaggedArr[][] = new int[][]{{1,2} , {3,4,5,6,7,8} , {9,10}};
		
		a.printarr(jaggedArr);
//		
 		sc.close();
		
		
	}
	
	
	public void printarr(int[][] arr) {
		
		for(int i[] : arr) {
			for(int j : i) {
				System.out.print(j + " ");
			}
			
			System.out.println();
		}
	}
	
	
	public int[][] create2dArr() {
		
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Number of rows: ");
		
		int rows = sc.nextInt();
		
		System.out.println("Enter Number of cols: ");
		
		int cols = sc.nextInt();
		
		int[][] arr = new int[rows][cols];
		
		for(int i = 0; i < arr.length; i++) {
			for(int j = 0; j < arr[i].length; j++) {
				System.out.println("Enter element [" + i + "][" + j + "]:");
				arr[i][j] = sc.nextInt();
			}
		}
		
		sc.close();
		
		return arr;
	}
			
}
