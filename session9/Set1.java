package session9;

import java.util.*;

public class Set1 {
	public static void main(String[] args) {
		Set s = new HashSet();
		
		
		System.out.println(s.isEmpty());

		System.out.println(s.remove(100));
		
		s.add(null);
		
		s.add(100);
		s.add("max");
		s.add("dell");
		s.add(11);
		s.add("pratham");
		s.add(11);
		
		System.out.println(s.add(null));
		System.out.println(s.add("max"));
 		
		Set<Integer> s1 = new HashSet<>();
		
		s1.add(1);
		s1.add(2);
		s1.add(3);
		
 		
		System.out.println(s.addAll(s1));
		
		System.out.println(s);
		
		System.out.println(s.isEmpty());
		
		System.out.println(s.remove(100));
		
		System.out.println(s);
		
		System.out.println(s.equals(s1));
	
		
	}
}
