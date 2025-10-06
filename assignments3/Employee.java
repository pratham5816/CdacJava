package assignments3;

public class Employee {
	private static int empNoCount;
	private static int totalSal;
	private int empNo;
	private int sal;
	
	static {
		empNoCount = 0;
	}
	
	public Employee(int salary) {
		empNoCount++;
		
		this.sal = salary;
		
		this.empNo = empNoCount;
		
		totalSal+=salary;
		
		
	}
	
	public static void getSalEmp() {
		System.out.println("Total Employees : " + empNoCount);
		System.out.println("Total Salary : " + totalSal);
		
	}
	
	public String toString() {
		return "Employee Number: " + this.empNo + " | Salary: " + this.sal;
	}
	
	public static void main(String []args) {
		Employee e1 = new Employee(5000);
		Employee e2 = new Employee(6000);
		Employee e3 = new Employee(4000);
		Employee e4 = new Employee(2000);
		
		System.out.println(e2);
		Employee.getSalEmp();
	}
	
	
	
}
