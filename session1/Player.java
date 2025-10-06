package session1;

public class Player {
	
	private String name;
	private String country;
	private static int teamNo;
	private static String teamName;
	
	static {
		teamNo = 122;
		teamName = "MI";
	}
	
	public Player() {
		this.country = "INDIA";
	}
	
	public Player(String name) {
		this(); // without this country will be null // we are calling default constructor in para const;
		this.name = name;
	}


	public String toString() {
		
		return "Name: " + this.name + "| country: " + this.country + "| teamNO: " + Player.teamNo + "| teamName: " + Player.teamName + ".";
		
	}
	
	
	public static void main(String []args) {
		
		Player p1 = new Player("NITESH");
		System.out.println(p1);
		
	}
}
