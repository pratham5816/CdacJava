package assignments4;

public class Total {
	public static void main(String args[]) {
		
		int[] arr = new int[] {1,2,1,2,8,4,7,7,5,6,6,7,8,9,0};
		
		Total x = new Total();
		
		System.out.println(x.total(arr));
		
		
	}
	
	public int total(int[] arr) {
		int s = 0;
		for(int i : arr) {
			s+=i;
		}
		return s;
	}
}
