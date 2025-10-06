package assignments2;
import java.util.*;

public class Area2 {
    static double area;
    static int radius;
   
    public static void main(String []args){
        init();
        cal();
        display();
    }  
    
    private static void init(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter raduis : ");
        radius = sc.nextInt();
        sc.close();
    }
    private static void cal(){
        area = 3.14 * radius * radius;
    }
    private static void display(){
         System.out.println("Area : " + area);
    }
}
