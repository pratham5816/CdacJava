package session9;

import java.util.TreeSet;

public class TreeSet1 {
	
	public static void main(String[] args) {
		
		TreeSet t = new TreeSet<>();
		
		System.out.println(t);
		
		
		
		
//		t.add(1);
//		t.add(22);
//		t.add("String");
//		t.add(1234f);
//		t.add(null);
//		
		
		t.add(11);
		t.add(193);
		t.add(133);
		t.add(11);
		t.add(33);
		
		
		TreeSet<String> t1 = new TreeSet<>();
		
		
		System.out.println(t1.remove("Fifa")); //  will return false;
		
		
		// t.add(null); // null ptr excep
		
		
		t1.add("pratham");
		t1.add("Fifa");
		t1.add("ham");
		t1.add("cdac");
		
		System.out.println(t1);
	
		System.out.println(t);
		
		System.out.println(t1.remove("Fifa"));
		
		System.out.println(t1);
		
		
		
	}
}
