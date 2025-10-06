package assignments2;
import java.util.*;

public class Accept_days {
    public static void main(String[] args){
    	get_y_m_d(630);
    }

    public static void get_y_m_d(int days){

        int years = days/365;
        int months = days/ 30;
       
        System.out.println("YEARS : " + years);
        System.out.println("Months : " + months);
        System.out.println("Days : " + days);
        
        
        
    }
}
