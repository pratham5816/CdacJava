import java.util.*;

public class SwitchCaseDemo {
	
	public static void main(String []args)
	{
		
		int a,b;
		
	    int c=0;
		
	    char ch,ans;
		
		Scanner S = new Scanner(System.in);
		
		
		
		do
		{
			System.out.println("a.Addition\t b.Substraction \t c.Multiplication \t d.Division \t e.Exit");
			
		    System.out.println("Enter your choice");
		    
		    ch = S.next().charAt(0);

            a = ' ';
            b = ' ';
		    
		    if(ch >= 'a' & ch <= 'e'){
                System.out.println("Enter 2 numbers");
			
			    a = S.nextInt();
			
			    b = S.nextInt();
            }
		    
		    
			switch (ch)
			{
			
			case 'a':
				
				c = a+b;
				
				System.out.println(a+" + "+b+" = "+c);
				
				break;
				
				
			case 'b':
				
				if (a>b)
				{
					c = a - b;
					
					System.out.println("the value of a is greater thus value will be minus from a as a ="+a+" and b =  "+b);
					
					System.out.println("Substraction of "+a+" - "+b+" ="+c);
					
				}
				else
				{
					
					c = b - a;
					
                    System.out.println("the value of b is greater thus value will be minus from b as b ="+b+" and a =  "+a);
					
					System.out.println("Substraction "+b+" - "+a+" = "+c);
					
				}
				
				break;
			
			case 'c':
				
				c = a * b;
				
				System.out.println("Multiplication of "+a+" * "+b+" = "+c);
			   
				 break;
				 
			
			case 'd':
				if (b==0)
				{
					
					System.out.println("Denominator cannaot be Zero");
				}
				else
				{
					
					c = a / b;
					
					System.out.println("Division of "+ a +" / "+ b +" = "+ c);
				}
				break;
				
				
			case 'e':
				
				System.exit(1);

			case ' ':
                System.out.println("Invalid choice !!!!!!");
                break;
                
			default:
					
				System.out.println("Invalid choice !!!!!!");
					
				 break;
			}
			
			System.out.println("Do You Want to continue? Y/N");
			
			ans = S.next().charAt(0);
            
		     
		}while(ans =='Y');
		
		S.close();
	}
	

}
