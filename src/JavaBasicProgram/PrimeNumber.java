package JavaBasicProgram;

import java.util.Scanner;

public class PrimeNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Prime Number is a number that is greater than 1 and divided 1 or itself only.
		Scanner sc = new Scanner(System.in);
		
	    System.out.println("Enter the any Number : ");
	    int num = sc.nextInt();
	  //int num =17;
	    
		int m,flag=0;
		
		m = num/2;
		System.out.println(m);
		if(num==0 || num==1)
		{
			System.out.println(num + " is not prime number");
		}
		else
		{
			for(int i=2; i<=m;i++)
			{
				if(num%i==0)
				{
					System.out.println(num +" is not prime number");
					flag = 1;
					break;
				}
			}
			if(flag==0)
			{
				System.out.println(num + " is prime number");
			}
		}
			
		
	}

}
