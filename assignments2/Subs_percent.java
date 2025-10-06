package assignments2;
import java.util.*;

public class Subs_percent {
    
    public static void main(String[] args){
        
        int[] arr = new int[5];

        Scanner sc = new Scanner(System.in);

        for(int i = 0; i < 5; i++){
            System.out.print("Enter num: ");
            int temp = sc.nextInt();
            arr[i] = temp;
        }

        sc.close();
        
        int ans[] = getPercentage(arr);

        System.out.println("The sum of all subs are " + ans[0] + " and the percentage is " + ans[1]);

    }


    private static int[] getPercentage(int[] arr){
        int sum = 0;

        for(int i : arr){
            sum += i;
        }

        return new int[]{sum , sum / arr.length}; 
    }

}

