package ques50;

public class myclass {
	public static void main(String[] args) {
		String s = new String("67, 89, 23, 67, 12, 55, 66");
		
		String[] arr = s.split(",");
		
		int sum = 0;
		
		for(String s1 : arr) {
			s1 = s1.trim();
  			sum += Integer.parseInt(s1);
		}
		
		System.out.println(sum);
		
	}
}
