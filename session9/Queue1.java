package session9;

import java.util.*;

public class Queue1 {
	public static void main(String[] args) {
		@suspendWarning
		Queue q = new LinkedList<>();
		
		
		System.out.println(q.isEmpty());
		
		q.offer("Pashan");
		q.offer(20);
		q.offer("Bavdhan");
		q.offer("Dell");
		q.offer("Mac");
		q.offer(null);
		q.offer(100);
		q.offer(2300);
	
		
		System.out.println(q.size());
		System.out.println(q.hashCode());
		System.out.println(q.isEmpty());
		System.out.println(q.peek());
		
		
		
		System.out.println(q);
		System.out.println(q.poll());
		System.out.println(q);
		System.out.println(q.remove());
		System.out.println(q);
		
		Queue<Integer> q2 = new LinkedList<>();
		
		
		
	}
}
