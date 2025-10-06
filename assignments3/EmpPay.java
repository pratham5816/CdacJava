package assignments3;

import java.util.*;

public class EmpPay {
	public static void main(String args[]) {
		
		Scanner sc = new Scanner(System.in);
		
		int sal = sc.nextInt();
		//int GrossSAL = 0;
		sc.close();
		
		
		if(sal < 1500) {
			sal += ((sal * 10)/100); //HRA
			sal += ((sal * 90)/100); //DA
			
		}else if(sal >= 1500) {
			sal+= 500; // HRA
			sal+= ((sal * 98)/100);
		}
		
		
		System.out.println(sal);
		
		
		
	}
}
