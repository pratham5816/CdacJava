package assignments5;

public class TwoBHK extends OneBHK{
	private int roomArea2;
	
	public TwoBHK() {
		System.out.println("Default cons of TwoBHK");
	}
	public TwoBHK(int roomArea , int hallArea , int price , int r2) {
		this.roomArea = roomArea;
		this.hallArea = hallArea;
		this.price = price;
		this.roomArea2 = r2;
	}
	
	public void display() {
		System.out.println("Room Area: " + roomArea + "sqft hallArea: " + hallArea + "sqrt Price: " + price + "Rs RoomArea2: " + roomArea2 +  " sqrt");
	}

}
