package session8;

import java.util.*;
import java.util.stream.Collectors;

public class ArrayList2 {
	public static void main(String[] args) {
		List<String> l = new ArrayList<>();
		
		l.add("pratham");
		l.add("harsh");
		l.add("jiya");
		l.add("pritam");
		l.add("adham");
		
		
		System.out.println(l.stream().
				map(String::toUpperCase).
				sorted().
				collect(Collectors.toList()));
		
		
		

		System.out.println(l);
		
		
		
		System.out.println(l.get(1));
		
		
		l.set(4 , "Neha");
		
		
		System.out.println(l);
		
		
		
		System.out.println(l.size());
		
		
		System.out.println(l.contains("pratham"));
		
		
		
		for(String i : l) {
			System.out.println(i);
		}
	}
}
