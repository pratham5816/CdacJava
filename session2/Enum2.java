package session2;

public class Enum2 {
	
	
	enum coffee{SMALL(30) , MEDIUM(50) , LARGE(100);
			
			
			private int price;
			
			private coffee(int p){
				this.price = p;
			}
			
			
			public void getPrice() {
				System.out.println("Price is : " + price);
			}
			
			
			
	};
	
	public static void main(String[] args) {
		
		
		coffee c = coffee.LARGE;
		
		c.getPrice();
		
	}
}
