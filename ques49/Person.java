package ques49;
import java.util.*;
public class Person {
	public static void main(String[] args) {
	
		
		Person p = new Person();
		p.checkV();
	}
	
	public void checkV() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter String: ");
		String str = sc.next();
		str = str.toLowerCase();
		int count = 0;
		for(char c : str.toCharArray()) {
			if(c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
				count++;
			}
		}
		
		System.out.println("No of vowels are: " + count);
		
		sc.close();
		
	}
}
