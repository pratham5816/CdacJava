package session8;

import java.util.*;

import assignments5.OneBHK;

public class ArrayList1 {
	public static void main(String[] args) {
		
		List l = new ArrayList<>();
		
		l.add("Pratham");
		l.add(10);
		l.add('k');
		l.add(new OneBHK(300,400,1200));
		l.add(12.34f);
		
		Iterator it = l.iterator();
		
		while(it.hasNext()) {
			System.out.println(it.next());
		}
		
		
	}
}
