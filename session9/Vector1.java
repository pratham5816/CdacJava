package session9;

import java.util.Vector;

public class Vector1 {
	
	public static void main(String[] args) {
		
		Vector v = new Vector();
		
		
		System.out.println(v.capacity());
		
		System.out.println(v.isEmpty());
		
		v.add("pratham");
		v.add(122);
		v.add(122f);
		v.add(2.345);
		v.add("jaibx");
		v.add(122);
		v.add(122f);
		v.add(2.345);
		v.add(122);
		v.add(122f);
		v.add(2.345);
		
		
		System.out.println(v);  // double in size 
		
		System.out.println(v.contains(122));
		
		System.out.println(v.capacity());
		
		System.out.println(v.get(4));
		
		System.out.println(v.elementAt(v.size() - 1));
		
		System.out.println(v.isEmpty());
		
		
	}
}
