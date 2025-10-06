package session2;

public class SwapArr {
	
	
	
	
	public static void main(String[] args) {
		
		Date[] d = new Date[2];
		
		
		
		Date d1 = new Date(25,9,2025);
		
		Date d2 = new Date(26,9,2025);
		
		d[0] = d1;
		d[1] = d2;
		
		
		System.out.println("Before Swap d1- " + d[0].toString());
		
		System.out.println("Before Swap d2- " + d[1].toString());
		
		SwapArr a = new SwapArr();
		
		System.out.println();
		
	    a.swap(d);
		
		

		System.out.println("After Swap d1- " + d[0].toString());
		
		System.out.println("After Swap d2- " + d[1].toString());
		
	}
	
	
	public void swap(Date[] arr) {
		Date temp = arr[0];
		arr[0] = arr[1];
		arr[1] = temp;
	}
}



