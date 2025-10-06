package assignments2;
import java.util.*;
public class Swap {
    public static void main(String args[]){
        int i , j;


        Scanner sc = new Scanner(System.in);

        System.out.println("ENTER NUM1: ");
        i = sc.nextInt();
        System.out.println("ENTER NUM2: ");
        j = sc.nextInt();

        System.out.println("BEFORE NUM1: " + i);
        
        System.out.println("BEFORE NUM2: " + j);



        i = i ^ j;
        j = i ^ j;
        i = i ^ j;

        System.out.println("AFTER NUM1: " + i);
        
        System.out.println("AFTER NUM2: " + j);

        sc.close();


    }

    public static void swapit(int i , int j){
            
    }
}
