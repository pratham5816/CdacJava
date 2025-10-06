package session7;

public class Pass_main {
	
	public static void main(String[] args) {
		
		
		int a , b = 0;
		int c = -1;
		
		try {
			a = Integer.parseInt(args[0]);
			b = Integer.parseInt(args[1]);
			c = a/b; 
		}catch(Exception e){
			if(e instanceof ArithmeticException) {
				System.out.println("Cant divide by zero");
			}else if(e instanceof ArrayIndexOutOfBoundsException) {
				System.out.println("No element Found");
			}else if(e instanceof NumberFormatException) {
				//System.out.println("HEllo - > ");
				e.printStackTrace();
			}
				
		}finally{
			System.out.println("cleanup code");
			System.out.println(c);
		}
	}
}
