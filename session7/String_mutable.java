package session7;

public class String_mutable {
	public static void main(String[] args) {
		StringBuffer s1 = new StringBuffer();
		
		char x = 'A';
		for(int i = 0; i < 10; i++) {
			s1.append(x);
			x++;
		}
		
		StringBuilder s2 = new StringBuilder("Infoway");
		
		s2.reverse();
		
		System.out.println(s2);
		
		System.out.println(s1);
		
		s2.append(" Technologies");
		
		System.out.println(s2);
		
		s2.replace(0,7,"package");
		
		System.out.println(s2);
	
	}
}
