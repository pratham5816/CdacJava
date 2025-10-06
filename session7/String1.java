package session7;

public class String1 {
	public static void main(String[] args) {
		String s1 = "saleel bagde";
		String s2 = "saleel bagde";
		
		String p1 = new String("janvi");
		String p2 = new String("janvi");
		String p3 = new String("Janvi");
		String p4 = new String("janvi ");
		String p5 = "";
		String p6 = null;
		
		System.out.println(s1 == s2);
		
		
		System.out.println(p1 == p2);
		
		
		System.out.println(p1.equals(p4.strip()));
		
		
		System.out.println(p2.equals(p3.toLowerCase()));
		
		
		System.out.println("blank? " + p5.isBlank());
		
		
		System.out.println("empty? " + p5.isEmpty());
		
		
		try {

		System.out.println("blank? " + p6.isEmpty());
		
		}catch(Exception e){
			System.out.println("Error " + e);
		}
		
		
		try {
			System.out.println("blank? " + p6.isEmpty());
			
			}catch(Exception e){
				System.out.println("Error " + e);
		}
		
		
		
		System.out.println(s2.length());
		
		System.out.println(p1.compareToIgnoreCase(p3));
		
		System.out.println(p1.equalsIgnoreCase(p3));
		
		
		
	}
}
