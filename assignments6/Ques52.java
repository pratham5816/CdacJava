package assignments6;

public class Ques52 {
	public static void main(String[] args) {
		
		try {
		Voter v = new Voter(12 , "pratham" , 22);
		Voter v1 = new Voter(12 , "pratham" , 12);
		System.out.println(v1);
		System.out.println(v);
		}catch(myEx e) {
			System.out.println(e);
		}
	
	}
}

class myEx extends Exception{
	public myEx(String msg){
		super(msg);
		
	}
}

class Voter{
	//voterId, name, age
	protected int id;
	protected String name;
	protected int age;
	
	
	Voter(int id , String name , int age) throws myEx{
	
		
		if(age < 18) {
			throw new myEx("Ilegal age for voter!");
		}
		
		this.id = id;
		this.name = name;
		this.age = age;
		
	} 
	
	public String toString() {
		return " Id:" + this.id + " Name: " + this.name + " Age: " + this.age;
	}
	
	
	
}
