package session9;

import java.util.*;
import java.util.Map.Entry;

public class HashMap1 {
	public static void main(String[] args) {
		
		HashMap<String , Integer> m = new HashMap<>();
		m.put(null , 0);
		System.out.println(m);
		
		m.put("aada" , 1);
		m.put("max" , 2);
		m.put("mad" ,3);
		m.put("GIGA" , 4);
		m.put("mad" , 44);
		
		
		
		System.out.println(m);
		
		System.out.println(m.keySet());
		
		System.out.println(m.values());
		
		System.out.println(m.size());
		
		
		
		System.out.println(m.entrySet());
		
		
		HashMap h = new HashMap();
		
		
		h.put("pratham" , 22);
		h.put("saru", 29);
		h.put(101, "Employee");
		h.put(102, "manager");
		h.put(103, "SalesMan");
		h.put(120.100f, 200);
		
		
		
		
		System.out.println(h);
		
		for(Entry<String , Integer> entry : m.entrySet()) {
			
			int i = entry.getValue();
			String k = entry.getKey();
					
			System.out.println(i + " -------- " + k);
			
			if(i == 44) {
				entry.setValue(null);
			}
		
		}
		
		System.out.println(h);
		
		
		
		
		
	}
}
