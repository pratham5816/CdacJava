package session1;

public class Employee {
	
		private int empNo;
		private String empName;
		private int salary;
		private static int sumSal;
		private static int count;
		
		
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
				return "Employee No : "+this.empNo + "| Employee Name : " +"| Salary : "+ this.salary;
		}
		
		
		public static int getSumSal() {
			return Employee.sumSal;
		}
		
		public static int getCount() {
			return Employee.count;
		}
		
		
		public static void main(String args[]) {
			Employee e1 = new Employee(12,"Pratham" , 6000);
			Employee e2 = new Employee(22,"Pratham" , 1000);
			Employee e3 = new Employee(42,"Pratham" , 7000);
			Employee e4 = new Employee(62,"Pratham" , 5000);
			
			
			
			System.out.println(Employee.getSumSal());
			System.out.println(Employee.getCount());
		}
		
		
		
}
