package session9;

import java.util.*;

public class HashTable1 {
	
	public static void main(String[] args) {
		
		
		Hashtable h = new Hashtable();
		
	//	h.put(null , null);   java.lang.NullPointerException
		h.put("dell", 3);
		h.put("dell", 4);
		h.put("pashan", 3);
		h.put("pune", 32);
		h.put("Baner", 33);
		h.put("MACINTOSH" , 45);
		
		System.out.println(h);
		
		System.out.println(h.containsKey("pashan"));
		
		System.out.println(3);
		
		System.out.println(h.get("MACINTOSH"));
		
		System.out.println(h.hashCode());
		
		
	}
}
