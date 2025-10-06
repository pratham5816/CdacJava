package session2;



public class Enum1 {
	
		
	enum months{JAN , FEB , NOV , DEC}
	
	public static void main(String[] args) {
		
		
		for(months s : months.values()) {
			System.out.println(s + " ");
		}
		
		
		for(months i : months.values()){
			System.out.println(i.ordinal());
		}
		
		

		
	}
}
