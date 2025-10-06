package assignments5;

public class Xyz {
	public static void main(String[] args) {
		
		
		TwoBHK[] arr = new TwoBHK[3];
		arr[0] = new TwoBHK(1100,20,1000,200);
		arr[1] = new TwoBHK(1200,230,1000,220);
		arr[2] = new TwoBHK(1300,330,2000, 150);
		
		int sumOfPrices = 0;
		
		for(TwoBHK i : arr) {
			i.display();
			sumOfPrices += i.price;
		}
		
		System.out.println("Sum of Prices of flats is : " + sumOfPrices);
		
	}
}
