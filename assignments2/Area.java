package assignments2;

import java.util.*;
public class Area {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double rad,a,c;

        System.out.println("ENTER RADIUS OF A CIRCLE");

        rad = sc.nextDouble();
        a = getArea(rad);
        c = circumference(rad);

        System.out.println("THE AREA OF CIRCLE IS " + a + " AND THE CIRCUMFERENCE IS " +c );
        
        sc.close();

    }



    public static double getArea(double r){
        return r*r;
    }        

    public static double circumference(double r){
        return 2 * r * 3.14;
    }
    
}