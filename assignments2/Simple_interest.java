package assignments2;
import java.util.*;

public class Simple_interest {
    public static void main(String args[]){
        int years;
        int amount;
        int rateOfInterest;

        Scanner sc = new Scanner(System.in);


        System.out.println("Enter Amt : ");
        amount = sc.nextInt();
        System.out.println("Enter Years : ");
        years = sc.nextInt();
        System.out.println("Enter rate of interest: ");
        rateOfInterest = sc.nextInt();

        int ans = getSP(amount , years , rateOfInterest);

        System.out.println("rate of interest is : " + ans);

        sc.close();
    }

    public static int getSP(int amount , int years , int roi){

        return (amount * (years * roi)) / 100;
    }
}
