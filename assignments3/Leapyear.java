package assignments3;

public class Leapyear {

	public static void main(String[] args) {
		
		System.out.println(isleap(2020));
		System.out.println(isleap(1900));
		System.out.println(isleap(2000));
		System.out.println(isleap(2023));
	}
	
	public static boolean isleap(int year) {
		if(year % 4 == 0 & year % 100 != 0) {
			return true;
		}else if(year % 400 == 0) {
			return true;
		}else {
			return false;
		}
		
	}
}
