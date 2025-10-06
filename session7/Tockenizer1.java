package session7;

import java.util.StringTokenizer;
import java.util.regex.Pattern;

public class Tockenizer1 {
	public static void main(String[] args) {
		System.out.println(Pattern.matches("kumar", "sachashvasviasvjasvkumarvasvasvasvewsav"));
		
		StringTokenizer st = new StringTokenizer("psca c BHA ascs DAC jks aca ksjckjb");
		
		
		while(st.hasMoreTokens()) {
			String s = st.nextToken();
			System.out.println(s);
		}
	}
}
