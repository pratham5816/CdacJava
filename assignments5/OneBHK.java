package assignments5;

public class OneBHK {
	protected int roomArea; 
	protected int hallArea; 
	protected int price;
	
	public OneBHK(){
		
	}
	public OneBHK(int r , int h , int p) {
		roomArea = r;
		hallArea = h;
		price = p;
	}
	
	public void display() {
		System.out.println("roomArea " + roomArea + " hallArea " + hallArea + " price " + price);
	}
	
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return "roomArea " + roomArea + " hallArea " + hallArea + " price " + price;

	}
}
