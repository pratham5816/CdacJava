package ques47;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Xyz {
	
	public static void main(String[] args) {
		Employee[] arr = new Employee[5];
		
		for(int i = 0; i < arr.length; i++) {
			arr[i] = new Employee();
		}
		
		Scanner sc = new Scanner(System.in);
		
		for(int i = 0; i < 5; i++) {
		
			try {
				
				System.out.println("Enter EMP ID " + (i+1) + ":");
				int eid = sc.nextInt();
				System.out.println("Enter EMP NAME " + (i+1) + ":" );
				String ename = sc.next();
				System.out.println("Enter EMP SALARY " + (i+1) + ":");
				int esal = sc.nextInt();
			
				Employee temp = new Employee(eid , ename , esal);
			
				for(Employee es : arr) {
					if(temp.equals(es)) {
						System.out.println("Employee already present or exists!");
					}
				
				}	
			
				arr[i] = temp;
			}
			catch(InputMismatchException e) {
				System.out.println("Beware Enter proper datatype for fields!");
			}
			
			
		 
		}
		sc.close();
		
		/// displaying using tostring method
		
		for(Employee es : arr) {
			System.out.println(es.toString());
		}
		
	}
}
