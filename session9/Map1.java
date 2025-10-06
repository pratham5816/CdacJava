package session9;

import java.util.*;

public class Map1 {
	
	public static void main(String[] args) {
		
		Map<String , Integer> m = new HashMap<>();
		
		m.put(null, null);
		m.put(null, 22);
		m.put("pratham" , 2);
		m.put("pratham" , 2);
		m.put("ham" , 2);
		m.put("pram" , 1);
		m.put("pm" , 3);
		
		
		
		
		System.out.println(m);
		
		m.put(null , 1000);
		
		System.out.println(m);
		
		System.out.println(m.containsKey("ham"));
		
		System.out.println(m.values());
		
		System.out.println(m.keySet());
		
		System.out.println(m.size());
		
		System.out.println(m.toString());
		
		
		List<Integer> li = new ArrayList<Integer>(m.values());
		
		for(int i : li) System.out.println(i);
		
		
		List<String> li2 = new ArrayList<String>(m.keySet());
		
		
		for(String i : li2) System.out.println(i);
		
		
		
		
		
		
		
		
	}
}
