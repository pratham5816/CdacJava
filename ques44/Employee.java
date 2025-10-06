package ques44;

public class Employee implements Taxable{
	
	protected int empNo;
	protected String empName;
	protected int salary;

	@Override
	public int calcTax() {
		return (int)(salary * incomeTax / 100);
	}
	
	public Employee(){
		
	}
	
	static {
		System.out.println("Static block is called");
	}
	
	
	
	
	public Employee(int e , String n , int s) {
			this.empNo = e;
			this.empName = n;
			this.salary  = s;
			
	}
	
	public String toString() {
			return "Employee No : "+this.empNo + "| Employee Name : " + this.empName +"| Salary : "+ this.salary;
	}
	
	
	public boolean equals(Employee e) {
		if(this.empNo == e.empNo)
			return true;

		return false;
	}


	
}
