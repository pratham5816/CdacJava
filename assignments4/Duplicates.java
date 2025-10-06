package assignments4;
import java.util.*;

public class Duplicates {
	
	public static void main(String args[]) {
		
		int[] arr = new int[] {1,2,1,2,8,4,7,7,5,6,6,7,8,9,0};
		Duplicates x = new Duplicates();
		
		x.dups(arr);
		
	}
	
	
	public void dups(int[] arr) {
		
		Set<Integer> st = new HashSet<>();
		
		for(int i = 0; i < arr.length; i++) {
			for(int j = i+1; j < arr.length; j++) {
				if(arr[i] == arr[j]) {
					st.add(arr[i]);
					continue;
				}
			}
		}
		
		for(int i : st) {
			System.out.print(i + " ");
		}
	}
}
