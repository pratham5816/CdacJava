package assignments3;
import java.util.*;
public class EligibleM {
	public static void main(String args[]) {
		
		int gender;
		int age;
		
		Scanner sc = new Scanner(System.in);
		
		
		System.out.println("Enter gender (Male 1 | Female 0) : ");
		gender = sc.nextInt();
		
		
		System.out.println("Enter Age: ");
		age = sc.nextInt();
		
		
		if(gender == 0 & age > 21) {
			System.out.println("Eligible");
		}else if(gender == 1 & age > 22) {
			System.out.println("Eligible");
		}else {
			System.out.println("Not Eligible");
		}
			
		sc.close();
				
	}
}
