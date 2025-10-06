package ques47;

import ques44.Taxable;

public class Product implements Taxable{
	//pid,price,quantity
	
	
	
	
	protected int pid;
	protected int price;
	protected int quantity;
	
	
	public Product(int p , int p1 , int q) {
		this.pid = p;
		this.price = p1;
		this.quantity = q;
	}
	
	public int calcTax() {
		return 0;
	}
	
	public int salesTax1() {
		return (int) (price * Taxable.salesTax / 100);
	}
	
}
