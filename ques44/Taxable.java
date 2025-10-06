package ques44;

public interface Taxable {
	final double salesTax = 7;
	final double incomeTax = 10.5;
	
	
	public abstract int calcTax();
}
