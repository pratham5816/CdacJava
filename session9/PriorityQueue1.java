package session9;

import java.util.*;
import java.util.stream.Collectors;


 class myvar{
	int i;
	String k;
	
	myvar(int i , String k) {
		this.i = i;
		this.k = k;
	}
	
	public String toString() {
		return i + "--" + k;
	}
}
public class PriorityQueue1 {
	
	public static void main(String[] args) {
		
		//PriorityQueue<myvar> pq = new PriorityQueue<myvar>(new mypqcomp());
		
		PriorityQueue<myvar> pq = new PriorityQueue<myvar>((a,b) -> Integer.compare(a.i , b.i));

		
		
		
		
		pq.add(new myvar(101 , "Emp"));
		pq.add(new myvar(100 , "Sales"));
		pq.add(new myvar(102 , "Delll"));
		
		
//
		System.out.println(pq.isEmpty());

		System.out.println(pq.offer(new myvar(123,"pratham")));
		
		System.out.println(pq.add(new myvar(182 , "neel")));
		
		
		System.out.println(pq);
		
////		
		List<myvar> s = pq.stream().sorted(new mypqcomp()).collect(Collectors.toList());

		System.out.println(s);
		
		for(myvar sss : pq) {
			System.out.println(sss.i);
		}
//		
		
		System.out.println(pq);
	
		
		
		myvar i = new myvar(11 , "praf");
		
		
		System.out.println(i.i);
		
		
	}

}
