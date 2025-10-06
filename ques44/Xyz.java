package ques44;

import java.util.Scanner;

import ques47.Product;

public class Xyz {
	public static void main(String[] args) {
		
		
		Scanner sc = new Scanner(System.in);
		
		
		System.out.print("Enter EmpNo :        ");
		int e = sc.nextInt();
		System.out.print("Enter EmpName :      ");
		String s = sc.next();
		System.out.print("Enter Salary :       ");
		int sal = sc.nextInt();
		
		Employee emp = new Employee(e , s , sal);
		
		System.out.print("Enter ProductId: ");
		int a = sc.nextInt();
		System.out.println("Enter Price: ");
		int b = sc.nextInt();
		System.out.println("Enter Quantity: ");
		int c = sc.nextInt();
		
		Product pro = new Product(a , b , c);
		
		System.out.println("Income Tax is: " + emp.calcTax());
		System.out.println("Sales Tax is: " + pro.salesTax1());
		
		
		sc.close();
	}
}
