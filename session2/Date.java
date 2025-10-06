package session2;

public class Date{
	private int dd,mm,yy;
	
	public Date(int d , int m , int y){
		dd = d;
		mm = m;
		yy = y;
	}
	
	
	public String toString() {
		return "Date - " + dd +"-"+mm+"-"+yy;
	}
	
	
}