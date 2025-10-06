package assignments6;
import java.util.*;
public class Ques51 {
	public static void main(String[] args) {
		
		
		
		getDay();
		
	}
	
	
	public static void getDay() {
		String[] weekends = new String[7];
		
		weekends[1] = "Monday";
		weekends[2] = "Tuesday";
		weekends[3] = "Wednesday";
		weekends[4] = "Thursday";
		weekends[5] = "Friday";
		weekends[6] = "Saturday";
		weekends[0]  = "Sunday";
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Number between 0 to 6 to get day!");
		
		try {
			int i = sc.nextInt();
			System.out.println("Day is " + weekends[i]);
		}catch(ArrayIndexOutOfBoundsException e) {
			e.printStackTrace();
			System.out.println("Invalid Entry by User. please enter valid number!");
		}catch(Exception e) {
			e.printStackTrace();
		}finally{
			System.out.println("Thanks! Ending program!");
		}
		
		
		sc.close();
		
	}
}
