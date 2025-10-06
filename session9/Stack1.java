package session9;

import java.util.*;


public class Stack1 {
	public static void main(String[] args) {
		Stack st = new Stack();
		
		System.out.println(st.pop());  // empty STACK
		
		st.push("pratham");
		st.push("Dell");
		st.push("Mac");
		st.push(6);
		st.push(7);
		st.push(8);
		st.push(9);
		st.push(10);
		st.push(11);
		st.push(12);
		
		
		
		System.out.println(st);
		System.out.println(st.pop());
		System.out.println(st);
		System.out.println(st.peek()); 
		
	}
}
