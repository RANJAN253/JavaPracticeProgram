package JavaMostImportProgram;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EvenAndOdd {

	public static void main(String[] args)
	{
		int a[] = {1,2,3,4,1};
		int n,i;
		int even=0, odd=0;
		
		//Scanner sc = new Scanner(System.in);
		
		//System.out.println("Enter the Number :");
		//n=sc.nextInt();
		 
	     // Loop to find even, odd sum
		for (i = 0; i < a.length; i++)
		{
			if (a[i] % 2 == 0)
			{
				even+=a[i];
			}
				
			else
			{
				odd+=a[i];
			}
				
		}
		int diff = even-odd;
		int len=a.length;
		//System.out.println("Even Index position sum:"+even);
		//System.out.println("Odd index positions sum:"+odd);
		
		System.out.println(len);
		System.out.println("1,2,3,4,1");
		System.out.println("Absulate Difference :"+diff);
		}
	}

