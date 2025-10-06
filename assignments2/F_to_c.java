package assignments2;
import java.util.*;

public class F_to_c {
    public static void main(String args[]){
        int far;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter temperature in Ferenheit : ");
        far = sc.nextInt();

        System.out.println("The temperature in calcius is : " + 5*(far-32)/9 );

        sc.close();
    }
}
