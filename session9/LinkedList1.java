package session9;
import java.util.*;
public class LinkedList1 {
	public static void main(String[] args) {
		
		LinkedList l = new LinkedList();
		//LinkedList<> l = new LinkedList<>();
		l.add(null);
		
		l.add(10);
		
		l.add("String");
		
		l.add(124.34f);
		
		l.add('A');
		
		l.add(10);
		
		System.out.println(l);
		
		System.out.println(l.remove());
		
		System.out.println(l.remove());
		
		System.out.println(l.add(12));
		
		System.out.println(l.contains("String"));
		
		System.out.println(l.offer(1));
		
		System.out.println(l);
		
		
		LinkedList<String> l2 = new LinkedList<String>();
		
		l2.add("pratham");
		l2.add("goodNight");
		l2.add("Sima");
		l2.add("java");
		l2.add("MacBook");
		
		
		List<String> l3 = new ArrayList<>();
		
		l3.add("pratham");
		l3.add("goodNight");
		l3.add("Sima");
		l3.add("java");
		l3.add("MacBook");
		
		
		System.out.println(l3);
//		Collections.sort(l2);
		Collections.sort(l3 , (a,b) -> b.compareTo(a));
		System.out.println(l3);
		
		
		Iterator<String> li = l3.iterator();
		
		while(li.hasNext()) {
			System.out.print(li.next() + " -- ");
		}
		
		
		
 	}
}
