package ArrayProgram;

import java.util.Scanner;

public class Sample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//public static int simpleArraySum(List<Integer> ar)
	     
	        Scanner sc = new Scanner(System.in);
	        System.out.println("Enter number: ");
	        int num =sc.nextInt();
	        
	        int sum=0;
	        
	        for(int i=0; i<num; i++)
	        {
	            sum+=sc.nextInt();
	            System.out.println(sum);
	        }
	       // return sum;

	    }

	}

