package ques47;



public class Employee {
	protected int empNo;
	protected String empName;
	protected int salary;
	protected static int sumSal;
	protected static int count;
	
	public Employee(){
		
	}
	static {
		System.out.println("Static block is called");
		Employee.count = 22;
		sumSal = 0;
	}
	
	
	public Employee(int e , String n , int s) {
			this.empNo = e;
			this.empName = n;
			this.salary  = s;
			
			
			count++;
			sumSal += s;
			
	}
	
	public String toString() {
			return "Employee No : "+this.empNo + "| Employee Name : " + this.empName +"| Salary : "+ this.salary;
	}
	
	
	public static int getSumSal() {
		return Employee.sumSal;
	}
	
	public static int getCount() {
		return Employee.count;
	}
	
	public boolean equals(Employee e) {
		if(this.empNo == e.empNo)
			return true;

		return false;
	}
	
	
	public static void main(String args[]) {
//		Employee e1 = new Employee(12,"Pratham" , 6000);
//		Employee e2 = new Employee(22,"Pratham" , 1000);
//		Employee e3 = new Employee(42,"Pratham" , 7000);
//		Employee e4 = new Employee(62,"Pratham" , 5000);
//		Employee e5 = new Employee(12,"Pratham" , 6000);
//		
		//System.out.println(e1.equals(e5));
//		
//		System.out.println(Employee.getSumSal());
//		System.out.println(Employee.getCount());
	}
}
