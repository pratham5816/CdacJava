package session7;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DateF{
	
	public static void main(String [] args) throws ParseException {
		Date d = new Date();
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		String S = sdf.format(d);
		
		System.out.println(S);
		
		Date d1 = sdf.parse(S);
		
		System.out.println(d1);
		
	}
}
